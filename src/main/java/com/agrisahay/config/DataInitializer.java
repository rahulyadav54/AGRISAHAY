package com.agrisahay.config;

import com.agrisahay.entity.*;
import com.agrisahay.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final CropDetailRepository cropRepository;
    private final GovernmentSchemeRepository schemeRepository;
    private final SchemeEligibilityRuleRepository schemeRuleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${agrisahay.admin.email:admin@agrisahay.in}")
    private String adminEmail;

    @Value("${agrisahay.admin.password:Admin@123}")
    private String adminPassword;

    public DataInitializer(UserRepository userRepository,
                           CropDetailRepository cropRepository,
                           GovernmentSchemeRepository schemeRepository,
                           SchemeEligibilityRuleRepository schemeRuleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.cropRepository = cropRepository;
        this.schemeRepository = schemeRepository;
        this.schemeRuleRepository = schemeRuleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmailIgnoreCase(adminEmail)) {
            User admin = new User();
            admin.setFullName("AgriSahay Administrator");
            admin.setEmail(adminEmail.toLowerCase());
            admin.setMobileNumber("9000000000");
            admin.setPasswordHash(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ADMIN);
            admin.setActive(true);
            userRepository.save(admin);
            log.info("Seeded default administrator account: {}", adminEmail);
        }

        if (cropRepository.count() == 0) {
            seedCrops();
            log.info("Seeded reference crop catalog");
        }

        if (schemeRepository.count() == 0) {
            seedSchemes();
            log.info("Seeded demonstration government schemes");
        }
    }

    private void seedCrops() {
        createCrop("Paddy (Rice)", "Cereal", "Alluvial,Clay,Loamy", "5.5", "7.5", "ALL", "Kharif,Rabi", "HIGH", 120, "20-25 quintals/acre");
        createCrop("Wheat", "Cereal", "Alluvial,Loamy,Black", "6.0", "7.5", "ALL", "Rabi", "MEDIUM", 130, "18-22 quintals/acre");
        createCrop("Maize", "Cereal", "Loamy,Alluvial,Red", "5.5", "7.5", "ALL", "Kharif,Rabi", "MEDIUM", 100, "20-28 quintals/acre");
        createCrop("Groundnut", "Oilseed", "Sandy,Red,Loamy", "6.0", "7.5", "Tamil Nadu,Gujarat,Andhra Pradesh,Karnataka", "Kharif,Rabi", "LOW", 110, "8-12 quintals/acre");
        createCrop("Cotton", "Cash Crop", "Black,Alluvial", "6.0", "8.0", "Maharashtra,Gujarat,Telangana,Tamil Nadu", "Kharif", "MEDIUM", 160, "8-12 quintals/acre");
        createCrop("Sugarcane", "Cash Crop", "Alluvial,Black,Loamy", "6.0", "7.8", "ALL", "Kharif,Zaid", "HIGH", 330, "35-45 tonnes/acre");
        createCrop("Chickpea (Gram)", "Pulse", "Loamy,Black,Alluvial", "6.0", "8.0", "ALL", "Rabi", "LOW", 105, "6-9 quintals/acre");
        createCrop("Tomato", "Vegetable", "Loamy,Red,Alluvial", "6.0", "7.0", "ALL", "Kharif,Rabi,Zaid", "MEDIUM", 85, "100-140 quintals/acre");
    }

    private void createCrop(String name, String category, String soils, String minPh, String maxPh,
                            String regions, String seasons, String water, int days, String yieldRange) {
        CropDetail c = new CropDetail();
        c.setCropName(name);
        c.setCropCategory(category);
        c.setSuitableSoilTypes(soils);
        c.setMinPh(new BigDecimal(minPh));
        c.setMaxPh(new BigDecimal(maxPh));
        c.setSuitableRegions(regions);
        c.setSuitableSeasons(seasons);
        c.setWaterRequirement(water);
        c.setDurationDays(days);
        c.setReferenceYieldRange(yieldRange);
        c.setReferenceSource("ICAR / State Agricultural University Reference (Sample)");
        c.setLastVerifiedDate(LocalDate.of(2026, 1, 15));
        c.setActive(true);
        cropRepository.save(c);
    }

    private void seedSchemes() {
        GovernmentScheme pmKisan = new GovernmentScheme();
        pmKisan.setSchemeName("PM-KISAN (Pradhan Mantri Kisan Samman Nidhi)");
        pmKisan.setDescription("Income support scheme for landholding farmer families across India.");
        pmKisan.setAuthority("Ministry of Agriculture & Farmers Welfare, Govt. of India");
        pmKisan.setCategory("Farmer financial assistance");
        pmKisan.setStateApplicability("ALL");
        pmKisan.setBenefits("Direct income support as per official central guidelines.");
        pmKisan.setRequiredDocuments("Aadhaar Card, Landholding Records, Bank Account Details");
        pmKisan.setOfficialUrl("https://pmkisan.gov.in/");
        pmKisan.setOfficialSource("pmkisan.gov.in (Demonstration Reference)");
        pmKisan.setVerificationDate(LocalDate.of(2026, 1, 15));
        pmKisan = schemeRepository.save(pmKisan);

        SchemeEligibilityRule r1 = new SchemeEligibilityRule();
        r1.setScheme(pmKisan);
        r1.setApplicableState("ALL");
        r1.setOwnershipRequired("OWNED");
        schemeRuleRepository.save(r1);

        GovernmentScheme pmfby = new GovernmentScheme();
        pmfby.setSchemeName("Pradhan Mantri Fasal Bima Yojana (PMFBY)");
        pmfby.setDescription("Crop insurance scheme providing financial support against crop loss due to natural calamities.");
        pmfby.setAuthority("Ministry of Agriculture & Farmers Welfare, Govt. of India");
        pmfby.setCategory("Crop insurance");
        pmfby.setStateApplicability("ALL");
        pmfby.setBenefits("Insurance coverage against pre-sowing to post-harvest crop losses.");
        pmfby.setRequiredDocuments("Land/Lease Records, Sowing Certificate, Aadhaar, Bank Passbook");
        pmfby.setOfficialUrl("https://pmfby.gov.in/");
        pmfby.setOfficialSource("pmfby.gov.in (Demonstration Reference)");
        pmfby.setVerificationDate(LocalDate.of(2026, 1, 15));
        pmfby = schemeRepository.save(pmfby);

        SchemeEligibilityRule r2 = new SchemeEligibilityRule();
        r2.setScheme(pmfby);
        r2.setApplicableState("ALL");
        r2.setOwnershipRequired("ANY");
        schemeRuleRepository.save(r2);

        GovernmentScheme shc = new GovernmentScheme();
        shc.setSchemeName("Soil Health Card Scheme");
        shc.setDescription("Provides soil nutrient status and fertilizer dosage recommendations to farmers.");
        shc.setAuthority("Department of Agriculture & Farmers Welfare");
        shc.setCategory("Soil health support");
        shc.setStateApplicability("ALL");
        shc.setBenefits("Periodic soil testing and nutrient management advisory.");
        shc.setRequiredDocuments("Aadhaar Card, Land Survey Details");
        shc.setOfficialUrl("https://soilhealth.dac.gov.in/");
        shc.setOfficialSource("soilhealth.dac.gov.in (Demonstration Reference)");
        shc.setVerificationDate(LocalDate.of(2026, 1, 15));
        shc = schemeRepository.save(shc);

        SchemeEligibilityRule r3 = new SchemeEligibilityRule();
        r3.setScheme(shc);
        r3.setApplicableState("ALL");
        r3.setOwnershipRequired("ANY");
        schemeRuleRepository.save(r3);

        GovernmentScheme kcc = new GovernmentScheme();
        kcc.setSchemeName("Kisan Credit Card (KCC)");
        kcc.setDescription("Provides timely and adequate credit support to farmers for cultivation and allied needs.");
        kcc.setAuthority("NABARD / Commercial & Cooperative Banks");
        kcc.setCategory("Agricultural loans");
        kcc.setStateApplicability("ALL");
        kcc.setBenefits("Short-term credit facility for crop production and farm maintenance.");
        kcc.setRequiredDocuments("KYC Documents, Land Records, Passport Photo");
        kcc.setOfficialUrl("https://www.myscheme.gov.in/");
        kcc.setOfficialSource("myscheme.gov.in (Demonstration Reference)");
        kcc.setVerificationDate(LocalDate.of(2026, 1, 15));
        kcc = schemeRepository.save(kcc);

        SchemeEligibilityRule r4 = new SchemeEligibilityRule();
        r4.setScheme(kcc);
        r4.setApplicableState("ALL");
        r4.setOwnershipRequired("ANY");
        schemeRuleRepository.save(r4);
    }
}
