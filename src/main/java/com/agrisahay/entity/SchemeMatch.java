package com.agrisahay.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "scheme_matches", indexes = {
    @Index(name = "idx_scheme_match_user", columnList = "user_id")
})
public class SchemeMatch extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scheme_id", nullable = false)
    private GovernmentScheme scheme;

    @Column(name = "eligibility_status", nullable = false, length = 50)
    private String eligibilityStatus;

    @Column(name = "satisfied_conditions", length = 600)
    private String satisfiedConditions;

    @Column(name = "unverified_conditions", length = 600)
    private String unverifiedConditions;

    @Column(name = "unsatisfied_conditions", length = 600)
    private String unsatisfiedConditions;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public GovernmentScheme getScheme() { return scheme; }
    public void setScheme(GovernmentScheme scheme) { this.scheme = scheme; }
    public String getEligibilityStatus() { return eligibilityStatus; }
    public void setEligibilityStatus(String eligibilityStatus) { this.eligibilityStatus = eligibilityStatus; }
    public String getSatisfiedConditions() { return satisfiedConditions; }
    public void setSatisfiedConditions(String satisfiedConditions) { this.satisfiedConditions = satisfiedConditions; }
    public String getUnverifiedConditions() { return unverifiedConditions; }
    public void setUnverifiedConditions(String unverifiedConditions) { this.unverifiedConditions = unverifiedConditions; }
    public String getUnsatisfiedConditions() { return unsatisfiedConditions; }
    public void setUnsatisfiedConditions(String unsatisfiedConditions) { this.unsatisfiedConditions = unsatisfiedConditions; }
}
