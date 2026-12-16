package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "land_details", indexes = {
    @Index(name = "idx_land_user_id", columnList = "user_id"),
    @Index(name = "idx_land_district", columnList = "district")
})
public class LandDetail extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "land_name", nullable = false, length = 120)
    private String landName;

    @Column(nullable = false, length = 80)
    private String state;

    @Column(nullable = false, length = 80)
    private String district;

    @Column(nullable = false, length = 100)
    private String village;

    @Column(name = "survey_number", length = 60)
    private String surveyNumber;

    @Column(name = "total_area", nullable = false, precision = 12, scale = 4)
    private BigDecimal totalArea;

    @Column(name = "measurement_unit", nullable = false, length = 20)
    private String measurementUnit = "ACRE";

    @Column(name = "area_in_acres", nullable = false, precision = 12, scale = 4)
    private BigDecimal areaInAcres;

    @Column(name = "ownership_status", nullable = false, length = 20)
    private String ownershipStatus = "OWNED";

    @Column(name = "irrigation_available", nullable = false)
    private boolean irrigationAvailable = false;

    @Column(name = "water_source", length = 80)
    private String waterSource;

    @Column(name = "irrigation_type", length = 80)
    private String irrigationType;

    @Column(name = "cultivation_status", length = 60)
    private String cultivationStatus = "ACTIVE";

    @Column(name = "document_path", length = 255)
    private String documentPath;

    @Column(nullable = false)
    private boolean active = true;

    @OneToMany(mappedBy = "land", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SoilDetail> soilRecords = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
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
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public List<SoilDetail> getSoilRecords() { return soilRecords; }
    public void setSoilRecords(List<SoilDetail> soilRecords) { this.soilRecords = soilRecords; }
}
