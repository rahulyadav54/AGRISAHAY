package com.agrisahay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "recommendation_details")
public class RecommendationDetail extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recommendation_id", nullable = false)
    private CropRecommendation recommendation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "crop_id", nullable = false)
    private CropDetail crop;

    @Column(name = "suitability_score", nullable = false)
    private int suitabilityScore;

    @Column(name = "supporting_factors", length = 600)
    private String supportingFactors;

    @Column(name = "limiting_factors", length = 600)
    private String limitingFactors;

    @Column(length = 400)
    private String considerations;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public CropRecommendation getRecommendation() { return recommendation; }
    public void setRecommendation(CropRecommendation recommendation) { this.recommendation = recommendation; }
    public CropDetail getCrop() { return crop; }
    public void setCrop(CropDetail crop) { this.crop = crop; }
    public int getSuitabilityScore() { return suitabilityScore; }
    public void setSuitabilityScore(int suitabilityScore) { this.suitabilityScore = suitabilityScore; }
    public String getSupportingFactors() { return supportingFactors; }
    public void setSupportingFactors(String supportingFactors) { this.supportingFactors = supportingFactors; }
    public String getLimitingFactors() { return limitingFactors; }
    public void setLimitingFactors(String limitingFactors) { this.limitingFactors = limitingFactors; }
    public String getConsiderations() { return considerations; }
    public void setConsiderations(String considerations) { this.considerations = considerations; }
}
