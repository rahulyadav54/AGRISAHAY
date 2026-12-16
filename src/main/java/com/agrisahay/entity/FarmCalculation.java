package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "farm_calculations", indexes = {
    @Index(name = "idx_farm_calc_user_id", columnList = "user_id")
})
public class FarmCalculation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "land_id")
    private LandDetail land;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "expense_id", nullable = false)
    private FarmExpense expense;

    @Column(name = "crop_name", nullable = false, length = 100)
    private String cropName;

    @Column(name = "cultivated_area", nullable = false, precision = 10, scale = 2)
    private BigDecimal cultivatedArea;

    @Column(name = "total_cost", nullable = false, precision = 14, scale = 2)
    private BigDecimal totalCost;

    @Column(name = "expected_yield", nullable = false, precision = 12, scale = 2)
    private BigDecimal expectedYield;

    @Column(name = "expected_selling_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal expectedSellingPrice;

    @Column(name = "expected_revenue", nullable = false, precision = 14, scale = 2)
    private BigDecimal expectedRevenue;

    @Column(name = "estimated_profit_or_loss", nullable = false, precision = 14, scale = 2)
    private BigDecimal estimatedProfitOrLoss;

    @Column(name = "profit_margin_percent", nullable = false, precision = 8, scale = 2)
    private BigDecimal profitMarginPercent;

    @Column(name = "break_even_price", precision = 12, scale = 2)
    private BigDecimal breakEvenPrice;

    @Column(length = 10, nullable = false)
    private String currency = "INR";

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public LandDetail getLand() { return land; }
    public void setLand(LandDetail land) { this.land = land; }
    public FarmExpense getExpense() { return expense; }
    public void setExpense(FarmExpense expense) { this.expense = expense; }
    public String getCropName() { return cropName; }
    public void setCropName(String cropName) { this.cropName = cropName; }
    public BigDecimal getCultivatedArea() { return cultivatedArea; }
    public void setCultivatedArea(BigDecimal cultivatedArea) { this.cultivatedArea = cultivatedArea; }
    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }
    public BigDecimal getExpectedYield() { return expectedYield; }
    public void setExpectedYield(BigDecimal expectedYield) { this.expectedYield = expectedYield; }
    public BigDecimal getExpectedSellingPrice() { return expectedSellingPrice; }
    public void setExpectedSellingPrice(BigDecimal expectedSellingPrice) { this.expectedSellingPrice = expectedSellingPrice; }
    public BigDecimal getExpectedRevenue() { return expectedRevenue; }
    public void setExpectedRevenue(BigDecimal expectedRevenue) { this.expectedRevenue = expectedRevenue; }
    public BigDecimal getEstimatedProfitOrLoss() { return estimatedProfitOrLoss; }
    public void setEstimatedProfitOrLoss(BigDecimal estimatedProfitOrLoss) { this.estimatedProfitOrLoss = estimatedProfitOrLoss; }
    public BigDecimal getProfitMarginPercent() { return profitMarginPercent; }
    public void setProfitMarginPercent(BigDecimal profitMarginPercent) { this.profitMarginPercent = profitMarginPercent; }
    public BigDecimal getBreakEvenPrice() { return breakEvenPrice; }
    public void setBreakEvenPrice(BigDecimal breakEvenPrice) { this.breakEvenPrice = breakEvenPrice; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
