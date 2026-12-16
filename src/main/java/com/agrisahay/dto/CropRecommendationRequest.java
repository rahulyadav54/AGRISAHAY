package com.agrisahay.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CropRecommendationRequest {

    @NotNull(message = "Land selection is required")
    private Long landId;

    @NotBlank(message = "Growing season is required")
    private String season;

    @NotBlank(message = "Water availability is required")
    private String waterAvailability;

    private String preferences;

    public Long getLandId() { return landId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }
    public String getWaterAvailability() { return waterAvailability; }
    public void setWaterAvailability(String waterAvailability) { this.waterAvailability = waterAvailability; }
    public String getPreferences() { return preferences; }
    public void setPreferences(String preferences) { this.preferences = preferences; }
}
