package com.agrisahay.dto;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class FarmerProfileDto {
    private Long userId;

    @NotBlank(message = "Full name is required")
    private String fullName;

    private String email;

    @NotBlank(message = "Mobile number is required")
    private String mobileNumber;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "Village is required")
    private String village;

    private String preferredLanguage;
    private String address;
    private Integer farmingExperienceYears;
    private BigDecimal totalLandholdingAcres;
    private String farmingCategory;
    private String preferredCrops;
    private BigDecimal annualIncome;
    private int profileCompletionPercent;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getPreferredLanguage() { return preferredLanguage; }
    public void setPreferredLanguage(String preferredLanguage) { this.preferredLanguage = preferredLanguage; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Integer getFarmingExperienceYears() { return farmingExperienceYears; }
    public void setFarmingExperienceYears(Integer farmingExperienceYears) { this.farmingExperienceYears = farmingExperienceYears; }
    public BigDecimal getTotalLandholdingAcres() { return totalLandholdingAcres; }
    public void setTotalLandholdingAcres(BigDecimal totalLandholdingAcres) { this.totalLandholdingAcres = totalLandholdingAcres; }
    public String getFarmingCategory() { return farmingCategory; }
    public void setFarmingCategory(String farmingCategory) { this.farmingCategory = farmingCategory; }
    public String getPreferredCrops() { return preferredCrops; }
    public void setPreferredCrops(String preferredCrops) { this.preferredCrops = preferredCrops; }
    public BigDecimal getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(BigDecimal annualIncome) { this.annualIncome = annualIncome; }
    public int getProfileCompletionPercent() { return profileCompletionPercent; }
    public void setProfileCompletionPercent(int profileCompletionPercent) { this.profileCompletionPercent = profileCompletionPercent; }
}
