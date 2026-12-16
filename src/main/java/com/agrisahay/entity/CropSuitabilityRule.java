package com.agrisahay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "crop_suitability_rules")
public class CropSuitabilityRule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "crop_id", nullable = false)
    private CropDetail crop;

    @Column(name = "soil_weight", nullable = false)
    private int soilWeight = 30;

    @Column(name = "ph_weight", nullable = false)
    private int phWeight = 20;

    @Column(name = "season_weight", nullable = false)
    private int seasonWeight = 20;

    @Column(name = "water_weight", nullable = false)
    private int waterWeight = 20;

    @Column(name = "region_weight", nullable = false)
    private int regionWeight = 10;

    @Column(length = 300)
    private String notes;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public CropDetail getCrop() { return crop; }
    public void setCrop(CropDetail crop) { this.crop = crop; }
    public int getSoilWeight() { return soilWeight; }
    public void setSoilWeight(int soilWeight) { this.soilWeight = soilWeight; }
    public int getPhWeight() { return phWeight; }
    public void setPhWeight(int phWeight) { this.phWeight = phWeight; }
    public int getSeasonWeight() { return seasonWeight; }
    public void setSeasonWeight(int seasonWeight) { this.seasonWeight = seasonWeight; }
    public int getWaterWeight() { return waterWeight; }
    public void setWaterWeight(int waterWeight) { this.waterWeight = waterWeight; }
    public int getRegionWeight() { return regionWeight; }
    public void setRegionWeight(int regionWeight) { this.regionWeight = regionWeight; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
