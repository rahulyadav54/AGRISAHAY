package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "scheme_eligibility_rules")
public class SchemeEligibilityRule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scheme_id", nullable = false)
    private GovernmentScheme scheme;

    @Column(name = "applicable_state", length = 120)
    private String applicableState = "ALL";

    @Column(name = "ownership_required", length = 30)
    private String ownershipRequired = "ANY";

    @Column(name = "max_landholding_acres", precision = 10, scale = 2)
    private BigDecimal maxLandholdingAcres;

    @Column(name = "max_annual_income", precision = 14, scale = 2)
    private BigDecimal maxAnnualIncome;

    @Column(name = "farmer_category", length = 80)
    private String farmerCategory;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public GovernmentScheme getScheme() { return scheme; }
    public void setScheme(GovernmentScheme scheme) { this.scheme = scheme; }
    public String getApplicableState() { return applicableState; }
    public void setApplicableState(String applicableState) { this.applicableState = applicableState; }
    public String getOwnershipRequired() { return ownershipRequired; }
    public void setOwnershipRequired(String ownershipRequired) { this.ownershipRequired = ownershipRequired; }
    public BigDecimal getMaxLandholdingAcres() { return maxLandholdingAcres; }
    public void setMaxLandholdingAcres(BigDecimal maxLandholdingAcres) { this.maxLandholdingAcres = maxLandholdingAcres; }
    public BigDecimal getMaxAnnualIncome() { return maxAnnualIncome; }
    public void setMaxAnnualIncome(BigDecimal maxAnnualIncome) { this.maxAnnualIncome = maxAnnualIncome; }
    public String getFarmerCategory() { return farmerCategory; }
    public void setFarmerCategory(String farmerCategory) { this.farmerCategory = farmerCategory; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
