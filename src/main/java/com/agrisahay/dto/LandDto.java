package com.agrisahay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class LandDto {
    private Long id;

    @NotBlank(message = "Land name is required")
    private String landName;

    @NotBlank(message = "State is required")
    private String state;

    @NotBlank(message = "District is required")
    private String district;

    @NotBlank(message = "Village is required")
    private String village;

    private String surveyNumber;

    @NotNull(message = "Total area is required")
    @DecimalMin(value = "0.01", message = "Total area must be greater than 0")
    private BigDecimal totalArea;

    @NotBlank(message = "Measurement unit is required")
    private String measurementUnit = "ACRE";

    private BigDecimal areaInAcres;

    @NotBlank(message = "Ownership status is required")
    private String ownershipStatus = "OWNED";

    private boolean irrigationAvailable;
    private String waterSource;
    private String irrigationType;
    private String cultivationStatus = "ACTIVE";
    private String documentPath;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLandName() { return landName; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public String getSurveyNumber() { return surveyNumber; }
    public void setSurveyNumber(String surveyNumber) { this.surveyNumber = surveyNumber; }
    public BigDecimal getTotalArea() { return totalArea; }
    public void setTotalArea(BigDecimal totalArea) { this.totalArea = totalArea; }
    public String getMeasurementUnit() { return measurementUnit; }
    public void setMeasurementUnit(String measurementUnit) { this.measurementUnit = measurementUnit; }
    public BigDecimal getAreaInAcres() { return areaInAcres; }
    public void setAreaInAcres(BigDecimal areaInAcres) { this.areaInAcres = areaInAcres; }
    public String getOwnershipStatus() { return ownershipStatus; }
    public void setOwnershipStatus(String ownershipStatus) { this.ownershipStatus = ownershipStatus; }
    public boolean isIrrigationAvailable() { return irrigationAvailable; }
    public void setIrrigationAvailable(boolean irrigationAvailable) { this.irrigationAvailable = irrigationAvailable; }
    public String getWaterSource() { return waterSource; }
    public void setWaterSource(String waterSource) { this.waterSource = waterSource; }
    public String getIrrigationType() { return irrigationType; }
    public void setIrrigationType(String irrigationType) { this.irrigationType = irrigationType; }
    public String getCultivationStatus() { return cultivationStatus; }
    public void setCultivationStatus(String cultivationStatus) { this.cultivationStatus = cultivationStatus; }
    public String getDocumentPath() { return documentPath; }
    public void setDocumentPath(String documentPath) { this.documentPath = documentPath; }
}
