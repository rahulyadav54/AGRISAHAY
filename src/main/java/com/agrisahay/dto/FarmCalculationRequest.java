package com.agrisahay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class FarmCalculationRequest {
    private Long landId;

    @NotBlank(message = "Crop name is required")
    private String cropName;

    @NotNull(message = "Cultivated area is required")
    @DecimalMin(value = "0.01", message = "Cultivated area must be greater than 0")
    private BigDecimal cultivatedArea;

    @DecimalMin(value = "0.0") private BigDecimal seedCost = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal fertilizerCost = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal pesticideCost = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal labourCost = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal irrigationCost = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal machineryRental = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal transportationCost = BigDecimal.ZERO;
    @DecimalMin(value = "0.0") private BigDecimal otherExpenses = BigDecimal.ZERO;

    @NotNull(message = "Expected yield is required")
    @DecimalMin(value = "0.0", message = "Expected yield cannot be negative")
    private BigDecimal expectedYield;

    @NotNull(message = "Expected selling price is required")
    @DecimalMin(value = "0.0", message = "Selling price cannot be negative")
    private BigDecimal expectedSellingPrice;

    private String currency = "INR";

    public Long getLandId() { return landId; }
    public void setLandId(Long landId) { this.landId = landId; }
    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public BigDecimal getCultivatedArea() { return cultivatedArea; }
    public void setCultivatedArea(BigDecimal cultivatedArea) { this.cultivatedArea = cultivatedArea; }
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
    public BigDecimal getExpectedYield() { return expectedYield; }
    public void setExpectedYield(BigDecimal expectedYield) { this.expectedYield = expectedYield; }
    public BigDecimal getExpectedSellingPrice() { return expectedSellingPrice; }
    public void setExpectedSellingPrice(BigDecimal expectedSellingPrice) { this.expectedSellingPrice = expectedSellingPrice; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
