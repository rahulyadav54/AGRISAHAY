package com.agrisahay.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "government_schemes")
public class GovernmentScheme extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "scheme_name", nullable = false, length = 200)
    private String schemeName;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false, length = 150)
    private String authority;

    @Column(nullable = false, length = 80)
    private String category;

    @Column(name = "state_applicability", nullable = false, length = 120)
    private String stateApplicability = "ALL";

    @Column(name = "target_beneficiaries", length = 255)
    private String targetBeneficiaries;

    @Column(name = "eligibility_criteria_summary", length = 600)
    private String eligibilityCriteriaSummary;

    @Column(name = "landholding_requirement", length = 200)
    private String landholdingRequirement;

    @Column(name = "income_requirement", length = 200)
    private String incomeRequirement;

    @Column(name = "required_documents", length = 500)
    private String requiredDocuments;

    @Column(length = 500)
    private String benefits;

    @Column(name = "application_process", length = 600)
    private String applicationProcess;

    @Column(name = "official_url", length = 300)
    private String officialUrl;

    @Column(name = "official_source", length = 255)
    private String officialSource;

    @Column(name = "verification_date")
    private LocalDate verificationDate;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSchemeName() { return schemeName; }
    public void setSchemeName(String schemeName) { this.schemeName = schemeName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAuthority() { return authority; }
    public void setAuthority(String authority) { this.authority = authority; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStateApplicability() { return stateApplicability; }
    public void setStateApplicability(String stateApplicability) { this.stateApplicability = stateApplicability; }
    public String getTargetBeneficiaries() { return targetBeneficiaries; }
    public void setTargetBeneficiaries(String targetBeneficiaries) { this.targetBeneficiaries = targetBeneficiaries; }
    public String getEligibilityCriteriaSummary() { return eligibilityCriteriaSummary; }
    public void setEligibilityCriteriaSummary(String eligibilityCriteriaSummary) { this.eligibilityCriteriaSummary = eligibilityCriteriaSummary; }
    public String getLandholdingRequirement() { return landholdingRequirement; }
    public void setLandholdingRequirement(String landholdingRequirement) { this.landholdingRequirement = landholdingRequirement; }
    public String getIncomeRequirement() { return incomeRequirement; }
    public void setIncomeRequirement(String incomeRequirement) { this.incomeRequirement = incomeRequirement; }
    public String getRequiredDocuments() { return requiredDocuments; }
    public void setRequiredDocuments(String requiredDocuments) { this.requiredDocuments = requiredDocuments; }
    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }
    public String getApplicationProcess() { return applicationProcess; }
    public void setApplicationProcess(String applicationProcess) { this.applicationProcess = applicationProcess; }
    public String getOfficialUrl() { return officialUrl; }
    public void setOfficialUrl(String officialUrl) { this.officialUrl = officialUrl; }
    public String getOfficialSource() { return officialSource; }
    public void setOfficialSource(String officialSource) { this.officialSource = officialSource; }
    public LocalDate getVerificationDate() { return verificationDate; }
    public void setVerificationDate(LocalDate verificationDate) { this.verificationDate = verificationDate; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
