package com.agrisahay.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDate;

public class SoilDto {
    private Long id;
    private Long landId;

    @NotBlank(message = "Soil type is required")
    private String soilType;

    @DecimalMin(value = "0.0", message = "Soil pH cannot be negative")
    @DecimalMax(value = "14.0", message = "Soil pH cannot exceed 14")
    private BigDecimal soilPh;

    @DecimalMin(value = "0.0", message = "Nitrogen cannot be negative")
    private BigDecimal nitrogen;

    @DecimalMin(value = "0.0", message = "Phosphorus cannot be negative")
    private BigDecimal phosphorus;

    @DecimalMin(value = "0.0", message = "Potassium cannot be negative")
    private BigDecimal potassium;

    @DecimalMin(value = "0.0", message = "Organic carbon cannot be negative")
    private BigDecimal organicCarbon;

    private LocalDate soilTestDate;
    private String soilTestingStatus = "UNKNOWN";
    private String observations;
    private String reportDocumentPath;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getLandId() { return landId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    public BigDecimal getSoilPh() { return soilPh; }
    public void setSoilPh(BigDecimal soilPh) { this.soilPh = soilPh; }
    public BigDecimal getNitrogen() { return nitrogen; }
    public void setNitrogen(BigDecimal nitrogen) { this.nitrogen = nitrogen; }
    public BigDecimal getPhosphorus() { return phosphorus; }
    public void setPhosphorus(BigDecimal phosphorus) { this.phosphorus = phosphorus; }
    public BigDecimal getPotassium() { return potassium; }
    public void setPotassium(BigDecimal potassium) { this.potassium = potassium; }
    public BigDecimal getOrganicCarbon() { return organicCarbon; }
    public void setOrganicCarbon(BigDecimal organicCarbon) { this.organicCarbon = organicCarbon; }
    public LocalDate getSoilTestDate() { return soilTestDate; }
    public void setSoilTestDate(LocalDate soilTestDate) { this.soilTestDate = soilTestDate; }
    public String getSoilTestingStatus() { return soilTestingStatus; }
    public void setSoilTestingStatus(String soilTestingStatus) { this.soilTestingStatus = soilTestingStatus; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
    public String getReportDocumentPath() { return reportDocumentPath; }
    public void setReportDocumentPath(String reportDocumentPath) { this.reportDocumentPath = reportDocumentPath; }
}
