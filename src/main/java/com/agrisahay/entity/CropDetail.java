package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "crop_details", indexes = {
    @Index(name = "idx_crop_name", columnList = "crop_name")
})
public class CropDetail extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "crop_name", nullable = false, unique = true, length = 100)
    private String cropName;

    @Column(name = "crop_category", nullable = false, length = 60)
    private String cropCategory;

    @Column(name = "suitable_soil_types", nullable = false, length = 255)
    private String suitableSoilTypes;

    @Column(name = "min_ph", precision = 4, scale = 2)
    private BigDecimal minPh;

    @Column(name = "max_ph", precision = 4, scale = 2)
    private BigDecimal maxPh;

    @Column(name = "suitable_npk_range", length = 200)
    private String suitableNpkRange;

    @Column(name = "suitable_regions", nullable = false, length = 255)
    private String suitableRegions;

    @Column(name = "suitable_seasons", nullable = false, length = 120)
    private String suitableSeasons;

    @Column(name = "water_requirement", nullable = false, length = 30)
    private String waterRequirement;

    @Column(name = "irrigation_requirement", length = 120)
    private String irrigationRequirement;

    @Column(name = "duration_days")
    private Integer durationDays;

    @Column(name = "reference_yield_range", length = 120)
    private String referenceYieldRange;

    @Column(name = "reference_source", length = 255)
    private String referenceSource;

    @Column(name = "last_verified_date")
    private LocalDate lastVerifiedDate;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public String getCropCategory() { return cropCategory; }
    public void setCropCategory(String cropCategory) { this.cropCategory = cropCategory; }
    public String getSuitableSoilTypes() { return suitableSoilTypes; }
    public void setSuitableSoilTypes(String suitableSoilTypes) { this.suitableSoilTypes = suitableSoilTypes; }
    public BigDecimal getMinPh() { return minPh; }
    public void setMinPh(BigDecimal minPh) { this.minPh = minPh; }
    public BigDecimal getMaxPh() { return maxPh; }
    public void setMaxPh(BigDecimal maxPh) { this.maxPh = maxPh; }
    public String getSuitableNpkRange() { return suitableNpkRange; }
    public void setSuitableNpkRange(String suitableNpkRange) { this.suitableNpkRange = suitableNpkRange; }
    public String getSuitableRegions() { return suitableRegions; }
    public void setSuitableRegions(String suitableRegions) { this.suitableRegions = suitableRegions; }
    public String getSuitableSeasons() { return suitableSeasons; }
    public void setSuitableSeasons(String suitableSeasons) { this.suitableSeasons = suitableSeasons; }
    public String getWaterRequirement() { return waterRequirement; }
    public void setWaterRequirement(String waterRequirement) { this.waterRequirement = waterRequirement; }
    public String getIrrigationRequirement() { return irrigationRequirement; }
    public void setIrrigationRequirement(String irrigationRequirement) { this.irrigationRequirement = irrigationRequirement; }
    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }
    public String getReferenceYieldRange() { return referenceYieldRange; }
    public void setReferenceYieldRange(String referenceYieldRange) { this.referenceYieldRange = referenceYieldRange; }
    public String getReferenceSource() { return referenceSource; }
    public void setReferenceSource(String referenceSource) { this.referenceSource = referenceSource; }
    public LocalDate getLastVerifiedDate() { return lastVerifiedDate; }
    public void setLastVerifiedDate(LocalDate lastVerifiedDate) { this.lastVerifiedDate = lastVerifiedDate; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
