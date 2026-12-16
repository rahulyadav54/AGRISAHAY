package com.agrisahay.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class CropRecommendationResponse {
    private Long id;
    private Long landId;
    private String landName;
    private String season;
    private String waterAvailability;
    private String incompleteInputsNote;
    private LocalDateTime createdAt;
    private List<RecommendedCropItem> recommendations;

    public static class RecommendedCropItem {
        private Long cropId;
        private String cropName;
        private String cropCategory;
        private int suitabilityScore;
        private String waterRequirement;
        private String suitableSeasons;
        private Integer durationDays;
        private String referenceYieldRange;
        private String referenceSource;
        private LocalDate lastVerifiedDate;
        private String supportingFactors;
        private String limitingFactors;
        private String considerations;

        public Long getCropId() { return cropId; }
        public void setCropId(Long cropId) { this.cropId = cropId; }
        public String getCropName() { return cropName; }
        public void setCropName(String cropName) { this.cropName = cropName; }
        public String getCropCategory() { return cropCategory; }
        public void setCropCategory(String cropCategory) { this.cropCategory = cropCategory; }
        public int getSuitabilityScore() { return suitabilityScore; }
        public void setSuitabilityScore(int suitabilityScore) { this.suitabilityScore = suitabilityScore; }
        public String getWaterRequirement() { return waterRequirement; }
        public void setWaterRequirement(String waterRequirement) { this.waterRequirement = waterRequirement; }
        public String getSuitableSeasons() { return suitableSeasons; }
        public void setSuitableSeasons(String suitableSeasons) { this.suitableSeasons = suitableSeasons; }
        public Integer getDurationDays() { return durationDays; }
        public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }
        public String getReferenceYieldRange() { return referenceYieldRange; }
        public void setReferenceYieldRange(String referenceYieldRange) { this.referenceYieldRange = referenceYieldRange; }
        public String getReferenceSource() { return referenceSource; }
        public void setReferenceSource(String referenceSource) { this.referenceSource = referenceSource; }
        public LocalDate getLastVerifiedDate() { return lastVerifiedDate; }
        public void setLastVerifiedDate(LocalDate lastVerifiedDate) { this.lastVerifiedDate = lastVerifiedDate; }
        public String getSupportingFactors() { return supportingFactors; }
        public void setSupportingFactors(String supportingFactors) { this.supportingFactors = supportingFactors; }
        public String getLimitingFactors() { return limitingFactors; }
        public void setLimitingFactors(String limitingFactors) { this.limitingFactors = limitingFactors; }
        public String getConsiderations() { return considerations; }
        public void setConsiderations(String considerations) { this.considerations = considerations; }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getLandId() { return landId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public String getLandName() { return landName; }
    public void setLandName(String landName) { this.landName = landName; }
    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }
    public String getWaterAvailability() { return waterAvailability; }
    public void setWaterAvailability(String waterAvailability) { this.waterAvailability = waterAvailability; }
    public String getIncompleteInputsNote() { return incompleteInputsNote; }
    public void setIncompleteInputsNote(String incompleteInputsNote) { this.incompleteInputsNote = incompleteInputsNote; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<RecommendedCropItem> getRecommendations() { return recommendations; }
    public void setRecommendations(List<RecommendedCropItem> recommendations) { this.recommendations = recommendations; }
}
