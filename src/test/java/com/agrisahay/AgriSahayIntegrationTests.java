package com.agrisahay;

import com.agrisahay.dto.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class AgriSahayIntegrationTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .apply(SecurityMockMvcConfigurers.springSecurity())
                .build();
    }

    private String registerFarmerAndGetToken(String email) throws Exception {
        RegisterRequest req = new RegisterRequest();
        req.setFullName("Test Farmer");
        req.setEmail(email);
        req.setMobileNumber("9876543210");
        req.setPassword("Farmer@123");
        req.setConfirmPassword("Farmer@123");
        req.setState("Tamil Nadu");
        req.setDistrict("Coimbatore");
        req.setVillage("Pollachi");

        MvcResult res = mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andReturn();

        JsonNode root = objectMapper.readTree(res.getResponse().getContentAsString());
        return root.path("data").path("token").asText();
    }

    @Test
    void fullEndToEndFarmerAndSecurityFlow() throws Exception {
        String emailA = "farmerA_" + UUID.randomUUID() + "@agrisahay.test";
        String emailB = "farmerB_" + UUID.randomUUID() + "@agrisahay.test";

        String tokenA = registerFarmerAndGetToken(emailA);
        String tokenB = registerFarmerAndGetToken(emailB);

        // 1. Farmer cannot access Admin endpoint
        mockMvc.perform(get("/api/admin/dashboard")
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isForbidden());

        // 2. Admin can login and access Admin dashboard
        LoginRequest adminLogin = new LoginRequest();
        adminLogin.setEmail("admin@agrisahay.in");
        adminLogin.setPassword("Admin@123");
        MvcResult adminRes = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(adminLogin)))
                .andExpect(status().isOk())
                .andReturn();
        String adminToken = objectMapper.readTree(adminRes.getResponse().getContentAsString())
                .path("data").path("token").asText();

        mockMvc.perform(get("/api/admin/dashboard")
                        .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isOk());

        // 3. Farmer A adds a land record (1 Hectare -> ~2.4711 Acres)
        LandDto landReq = new LandDto();
        landReq.setLandName("North Plot");
        landReq.setState("Tamil Nadu");
        landReq.setDistrict("Coimbatore");
        landReq.setVillage("Pollachi");
        landReq.setTotalArea(new BigDecimal("1.0"));
        landReq.setMeasurementUnit("HECTARE");
        landReq.setOwnershipStatus("OWNED");
        landReq.setIrrigationAvailable(true);

        MvcResult landRes = mockMvc.perform(post("/api/lands")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(landReq)))
                .andExpect(status().isCreated())
                .andReturn();
        Long landId = objectMapper.readTree(landRes.getResponse().getContentAsString())
                .path("data").path("id").asLong();

        // 4. Farmer B cannot access Farmer A's land record
        mockMvc.perform(get("/api/lands/" + landId)
                        .header("Authorization", "Bearer " + tokenB))
                .andExpect(status().isUnauthorized());

        // 5. Farmer A adds soil details
        SoilDto soilReq = new SoilDto();
        soilReq.setSoilType("Loamy");
        soilReq.setSoilPh(new BigDecimal("6.5"));
        soilReq.setSoilTestingStatus("TESTED");

        mockMvc.perform(post("/api/lands/" + landId + "/soil")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(soilReq)))
                .andExpect(status().isCreated());

        // 6. Crop recommendation
        CropRecommendationRequest recReq = new CropRecommendationRequest();
        recReq.setLandId(landId);
        recReq.setSeason("Kharif");
        recReq.setWaterAvailability("HIGH");

        MvcResult recRes = mockMvc.perform(post("/api/crops/recommendations")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(recReq)))
                .andExpect(status().isCreated())
                .andReturn();
        assertThat(objectMapper.readTree(recRes.getResponse().getContentAsString())
                .path("data").path("recommendations").size()).isGreaterThan(0);

        // 7. Scheme eligibility check
        mockMvc.perform(post("/api/schemes/check-eligibility")
                        .header("Authorization", "Bearer " + tokenA))
                .andExpect(status().isOk());

        // 8. Loan EMI calculation (0% interest edge case)
        LoanEstimateRequest zeroLoan = new LoanEstimateRequest();
        zeroLoan.setRequestedLoanAmount(new BigDecimal("12000"));
        zeroLoan.setAnnualInterestRate(BigDecimal.ZERO);
        zeroLoan.setRepaymentMonths(12);
        zeroLoan.setMonthlyHouseholdIncome(new BigDecimal("20000"));
        zeroLoan.setMonthlyHouseholdExpenses(new BigDecimal("10000"));

        MvcResult loanRes = mockMvc.perform(post("/api/loans/estimate")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(zeroLoan)))
                .andExpect(status().isCreated())
                .andReturn();
        BigDecimal emi = objectMapper.readTree(loanRes.getResponse().getContentAsString())
                .path("data").path("monthlyEmi").decimalValue();
        assertThat(emi).isEqualByComparingTo("1000.00");

        // 9. Farm cost & profit calculation
        FarmCalculationRequest farmReq = new FarmCalculationRequest();
        farmReq.setLandId(landId);
        farmReq.setCropName("Paddy");
        farmReq.setCultivatedArea(new BigDecimal("2.0"));
        farmReq.setSeedCost(new BigDecimal("2000"));
        farmReq.setFertilizerCost(new BigDecimal("3000"));
        farmReq.setExpectedYield(new BigDecimal("40"));
        farmReq.setExpectedSellingPrice(new BigDecimal("2000"));

        MvcResult farmRes = mockMvc.perform(post("/api/farm-calculations")
                        .header("Authorization", "Bearer " + tokenA)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(farmReq)))
                .andExpect(status().isCreated())
                .andReturn();
        BigDecimal profit = objectMapper.readTree(farmRes.getResponse().getContentAsString())
                .path("data").path("estimatedProfitOrLoss").decimalValue();
        assertThat(profit).isEqualByComparingTo("75000.00");
    }
}
