package com.agrisahay.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "crop_recommendations", indexes = {
    @Index(name = "idx_rec_user_id", columnList = "user_id")
})
public class CropRecommendation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "land_id", nullable = false)
    private LandDetail land;

    @Column(nullable = false, length = 40)
    private String season;

    @Column(name = "water_availability", nullable = false, length = 30)
    private String waterAvailability;

    @Column(length = 255)
    private String preferences;

    @Column(name = "incomplete_inputs_note", length = 500)
    private String incompleteInputsNote;

    @OneToMany(mappedBy = "recommendation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<RecommendationDetail> details = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public LandDetail getLand() { return land; }
    public void setLand(LandDetail land) { this.land = land; }
    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }
    public String getWaterAvailability() { return waterAvailability; }
    public void setWaterAvailability(String waterAvailability) { this.waterAvailability = waterAvailability; }
    public String getPreferences() { return preferences; }
    public void setPreferences(String preferences) { this.preferences = preferences; }
    public String getIncompleteInputsNote() { return incompleteInputsNote; }
    public void setIncompleteInputsNote(String incompleteInputsNote) { this.incompleteInputsNote = incompleteInputsNote; }
    public List<RecommendationDetail> getDetails() { return details; }
    public void setDetails(List<RecommendationDetail> details) { this.details = details; }
}
