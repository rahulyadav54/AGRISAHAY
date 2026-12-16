package com.agrisahay.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FarmCalculationResponse {
    private Long id;
    private Long landId;
    private String cropName;
    private BigDecimal cultivatedArea;
    private BigDecimal totalCost;
    private BigDecimal costPerUnitArea;
    private BigDecimal expectedYield;
    private BigDecimal expectedSellingPrice;
    private BigDecimal expectedRevenue;
    private BigDecimal revenuePerUnitArea;
    private BigDecimal estimatedProfitOrLoss;
    private BigDecimal profitMarginPercent;
    private BigDecimal breakEvenPrice;
    private String currency;
    private BigDecimal seedCost;
    private BigDecimal fertilizerCost;
    private BigDecimal pesticideCost;
    private BigDecimal labourCost;
    private BigDecimal irrigationCost;
    private BigDecimal machineryRental;
    private BigDecimal transportationCost;
    private BigDecimal otherExpenses;
    private String advisoryDisclaimer;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getLandId() { return landId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public BigDecimal getCultivatedArea() { return cultivatedArea; }
    public void setCultivatedArea(BigDecimal cultivatedArea) { this.cultivatedArea = cultivatedArea; }
    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }
    public BigDecimal getCostPerUnitArea() { return costPerUnitArea; }
    public void setCostPerUnitArea(BigDecimal costPerUnitArea) { this.costPerUnitArea = costPerUnitArea; }
    public BigDecimal getExpectedYield() { return expectedYield; }
    public void setExpectedYield(BigDecimal expectedYield) { this.expectedYield = expectedYield; }
    public BigDecimal getExpectedSellingPrice() { return expectedSellingPrice; }
    public void setExpectedSellingPrice(BigDecimal expectedSellingPrice) { this.expectedSellingPrice = expectedSellingPrice; }
    public BigDecimal getExpectedRevenue() { return expectedRevenue; }
    public void setExpectedRevenue(BigDecimal expectedRevenue) { this.expectedRevenue = expectedRevenue; }
    public BigDecimal getRevenuePerUnitArea() { return revenuePerUnitArea; }
    public void setRevenuePerUnitArea(BigDecimal revenuePerUnitArea) { this.revenuePerUnitArea = revenuePerUnitArea; }
    public BigDecimal getEstimatedProfitOrLoss() { return estimatedProfitOrLoss; }
    public void setEstimatedProfitOrLoss(BigDecimal estimatedProfitOrLoss) { this.estimatedProfitOrLoss = estimatedProfitOrLoss; }
    public BigDecimal getProfitMarginPercent() { return profitMarginPercent; }
    public void setProfitMarginPercent(BigDecimal profitMarginPercent) { this.profitMarginPercent = profitMarginPercent; }
    public BigDecimal getBreakEvenPrice() { return breakEvenPrice; }
    public void setBreakEvenPrice(BigDecimal breakEvenPrice) { this.breakEvenPrice = breakEvenPrice; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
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
    public String getAdvisoryDisclaimer() { return advisoryDisclaimer; }
    public void setAdvisoryDisclaimer(String advisoryDisclaimer) { this.advisoryDisclaimer = advisoryDisclaimer; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
