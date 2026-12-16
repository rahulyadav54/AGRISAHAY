package com.agrisahay.dto;

import java.time.LocalDate;

public class SchemeMatchDto {
    private Long id;
    private Long schemeId;
    private String schemeName;
    private String authority;
    private String category;
    private String eligibilityStatus;
    private String satisfiedConditions;
    private String unverifiedConditions;
    private String unsatisfiedConditions;
    private String requiredDocuments;
    private String benefits;
    private String officialUrl;
    private String officialSource;
    private LocalDate verificationDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSchemeId() { return schemeId; }
    public void setSchemeId(Long schemeId) { this.schemeId = schemeId; }
    public String getSchemeName() { return schemeName; }
    public void setSchemeName(String schemeName) { this.schemeName = schemeName; }
    public String getAuthority() { return authority; }
    public void setAuthority(String authority) { this.authority = authority; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getEligibilityStatus() { return eligibilityStatus; }
    public void setEligibilityStatus(String eligibilityStatus) { this.eligibilityStatus = eligibilityStatus; }
    public String getSatisfiedConditions() { return satisfiedConditions; }
    public void setSatisfiedConditions(String satisfiedConditions) { this.satisfiedConditions = satisfiedConditions; }
    public String getUnverifiedConditions() { return unverifiedConditions; }
    public void setUnverifiedConditions(String unverifiedConditions) { this.unverifiedConditions = unverifiedConditions; }
    public String getUnsatisfiedConditions() { return unsatisfiedConditions; }
    public void setUnsatisfiedConditions(String unsatisfiedConditions) { this.unsatisfiedConditions = unsatisfiedConditions; }
    public String getRequiredDocuments() { return requiredDocuments; }
    public void setRequiredDocuments(String requiredDocuments) { this.requiredDocuments = requiredDocuments; }
    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }
    public String getOfficialUrl() { return officialUrl; }
    public void setOfficialUrl(String officialUrl) { this.officialUrl = officialUrl; }
    public String getOfficialSource() { return officialSource; }
    public void setOfficialSource(String officialSource) { this.officialSource = officialSource; }
    public LocalDate getVerificationDate() { return verificationDate; }
    public void setVerificationDate(LocalDate verificationDate) { this.verificationDate = verificationDate; }
}
