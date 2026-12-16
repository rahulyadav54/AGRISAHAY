package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "farmer_profiles", indexes = {
    @Index(name = "idx_farmer_state_district", columnList = "state, district")
})
public class FarmerProfile extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false, length = 80)
    private String state;

    @Column(nullable = false, length = 80)
    private String district;

    @Column(nullable = false, length = 100)
    private String village;

    @Column(name = "preferred_language", nullable = false, length = 40)
    private String preferredLanguage = "English";

    @Column(length = 255)
    private String address;

    @Column(name = "farming_experience_years")
    private Integer farmingExperienceYears;

    @Column(name = "total_landholding_acres", precision = 10, scale = 2)
    private BigDecimal totalLandholdingAcres;

    @Column(name = "farming_category", length = 60)
    private String farmingCategory;

    @Column(name = "preferred_crops", length = 255)
    private String preferredCrops;

    @Column(name = "annual_income", precision = 14, scale = 2)
    private BigDecimal annualIncome;

    @Column(name = "profile_completion_percent", nullable = false)
    private int profileCompletionPercent = 50;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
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
