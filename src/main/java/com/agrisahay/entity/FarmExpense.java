package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "farm_expenses")
public class FarmExpense extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "seed_cost", precision = 12, scale = 2)
    private BigDecimal seedCost = BigDecimal.ZERO;

    @Column(name = "fertilizer_cost", precision = 12, scale = 2)
    private BigDecimal fertilizerCost = BigDecimal.ZERO;

    @Column(name = "pesticide_cost", precision = 12, scale = 2)
    private BigDecimal pesticideCost = BigDecimal.ZERO;

    @Column(name = "labour_cost", precision = 12, scale = 2)
    private BigDecimal labourCost = BigDecimal.ZERO;

    @Column(name = "irrigation_cost", precision = 12, scale = 2)
    private BigDecimal irrigationCost = BigDecimal.ZERO;

    @Column(name = "machinery_rental", precision = 12, scale = 2)
    private BigDecimal machineryRental = BigDecimal.ZERO;

    @Column(name = "transportation_cost", precision = 12, scale = 2)
    private BigDecimal transportationCost = BigDecimal.ZERO;

    @Column(name = "other_expenses", precision = 12, scale = 2)
    private BigDecimal otherExpenses = BigDecimal.ZERO;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BigDecimal getSeedCost() { return seedCost; }
    public void setSeedCost(BigDecimal seedCost) { this.seedCost = seedCost; }
    public BigDecimal getFertilizerCost() { return fertilizerCost; }
    public void setFertilizerCost(BigDecimal fertilizerCost) { this.fertilizerCost = fertilizerCost; }
    public BigDecimal getPesticideCost() { return pesticideCost; }
    public void setPesticideCost(BigDecimal pesticideCost) { this.pesticideCost = pesticideCost; }
    public BigDecimal getLabourCost() { return labourCost; }
    public void setLabourCost(BigDecimal labourCost) { this.labourCost = labourCost; }
    public BigDecimal getIrrigationCost() { return irrigationCost; }
    public void setIrrigationCost(BigDecimal irrigationCost) { this.irrigationCost = irrigationCost; }
    public BigDecimal getMachineryRental() { return machineryRental; }
    public void setMachineryRental(BigDecimal machineryRental) { this.machineryRental = machineryRental; }
    public BigDecimal getTransportationCost() { return transportationCost; }
    public void setTransportationCost(BigDecimal transportationCost) { this.transportationCost = transportationCost; }
    public BigDecimal getOtherExpenses() { return otherExpenses; }
    public void setOtherExpenses(BigDecimal otherExpenses) { this.otherExpenses = otherExpenses; }
}
