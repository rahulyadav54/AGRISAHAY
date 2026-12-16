package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "soil_details", indexes = {
    @Index(name = "idx_soil_land_id", columnList = "land_id")
})
public class SoilDetail extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "land_id", nullable = false)
    private LandDetail land;

    @Column(name = "soil_type", nullable = false, length = 60)
    private String soilType;

    @Column(name = "soil_ph", precision = 4, scale = 2)
    private BigDecimal soilPh;

    @Column(precision = 8, scale = 2)
    private BigDecimal nitrogen;

    @Column(precision = 8, scale = 2)
    private BigDecimal phosphorus;

    @Column(precision = 8, scale = 2)
    private BigDecimal potassium;

    @Column(name = "organic_carbon", precision = 6, scale = 2)
    private BigDecimal organicCarbon;

    @Column(name = "soil_test_date")
    private LocalDate soilTestDate;

    @Column(name = "soil_testing_status", nullable = false, length = 30)
    private String soilTestingStatus = "UNKNOWN";

    @Column(length = 500)
    private String observations;

    @Column(name = "report_document_path", length = 255)
    private String reportDocumentPath;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LandDetail getLand() { return land; }
    public void setLand(LandDetail land) { this.land = land; }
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
