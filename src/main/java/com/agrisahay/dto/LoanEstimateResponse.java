package com.agrisahay.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LoanEstimateResponse {
    private Long id;
    private BigDecimal requestedLoanAmount;
    private BigDecimal annualInterestRate;
    private int repaymentMonths;
    private BigDecimal monthlyEmi;
    private BigDecimal totalRepayment;
    private BigDecimal totalInterest;
    private BigDecimal monthlySurplusAfterEmi;
    private BigDecimal debtToIncomeRatio;
    private String affordabilityIndicator;
    private String advisoryDisclaimer;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BigDecimal getRequestedLoanAmount() { return requestedLoanAmount; }
    public void setRequestedLoanAmount(BigDecimal requestedLoanAmount) { this.requestedLoanAmount = requestedLoanAmount; }
    public BigDecimal getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(BigDecimal annualInterestRate) { this.annualInterestRate = annualInterestRate; }
    public int getRepaymentMonths() { return repaymentMonths; }
    public void setRepaymentMonths(int repaymentMonths) { this.repaymentMonths = repaymentMonths; }
    public BigDecimal getMonthlyEmi() { return monthlyEmi; }
    public void setMonthlyEmi(BigDecimal monthlyEmi) { this.monthlyEmi = monthlyEmi; }
    public BigDecimal getTotalRepayment() { return totalRepayment; }
    public void setTotalRepayment(BigDecimal totalRepayment) { this.totalRepayment = totalRepayment; }
    public BigDecimal getTotalInterest() { return totalInterest; }
    public void setTotalInterest(BigDecimal totalInterest) { this.totalInterest = totalInterest; }
    public BigDecimal getMonthlySurplusAfterEmi() { return monthlySurplusAfterEmi; }
    public void setMonthlySurplusAfterEmi(BigDecimal monthlySurplusAfterEmi) { this.monthlySurplusAfterEmi = monthlySurplusAfterEmi; }
    public BigDecimal getDebtToIncomeRatio() { return debtToIncomeRatio; }
    public void setDebtToIncomeRatio(BigDecimal debtToIncomeRatio) { this.debtToIncomeRatio = debtToIncomeRatio; }
    public String getAffordabilityIndicator() { return affordabilityIndicator; }
    public void setAffordabilityIndicator(String affordabilityIndicator) { this.affordabilityIndicator = affordabilityIndicator; }
    public String getAdvisoryDisclaimer() { return advisoryDisclaimer; }
    public void setAdvisoryDisclaimer(String advisoryDisclaimer) { this.advisoryDisclaimer = advisoryDisclaimer; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
