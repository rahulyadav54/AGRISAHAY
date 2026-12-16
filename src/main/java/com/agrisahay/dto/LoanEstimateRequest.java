package com.agrisahay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class LoanEstimateRequest {

    @DecimalMin(value = "0.0", message = "Income cannot be negative")
    private BigDecimal annualHouseholdIncome = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Income cannot be negative")
    private BigDecimal annualAgriculturalIncome = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Income cannot be negative")
    private BigDecimal monthlyHouseholdIncome = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Expenses cannot be negative")
    private BigDecimal monthlyHouseholdExpenses = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Existing EMI cannot be negative")
    private BigDecimal existingMonthlyEmi = BigDecimal.ZERO;

    @NotNull(message = "Requested loan amount is required")
    @DecimalMin(value = "100.0", message = "Loan amount must be at least 100")
    private BigDecimal requestedLoanAmount;

    @NotNull(message = "Annual interest rate is required")
    @DecimalMin(value = "0.0", message = "Interest rate cannot be negative")
    private BigDecimal annualInterestRate;

    @Min(value = 1, message = "Repayment duration must be at least 1 month")
    private int repaymentMonths;

    public BigDecimal getAnnualHouseholdIncome() { return annualHouseholdIncome; }
    public void setAnnualHouseholdIncome(BigDecimal annualHouseholdIncome) { this.annualHouseholdIncome = annualHouseholdIncome; }
    public BigDecimal getAnnualAgriculturalIncome() { return annualAgriculturalIncome; }
    public void setAnnualAgriculturalIncome(BigDecimal annualAgriculturalIncome) { this.annualAgriculturalIncome = annualAgriculturalIncome; }
    public BigDecimal getMonthlyHouseholdIncome() { return monthlyHouseholdIncome; }
    public void setMonthlyHouseholdIncome(BigDecimal monthlyHouseholdIncome) { this.monthlyHouseholdIncome = monthlyHouseholdIncome; }
    public BigDecimal getMonthlyHouseholdExpenses() { return monthlyHouseholdExpenses; }
    public void setMonthlyHouseholdExpenses(BigDecimal monthlyHouseholdExpenses) { this.monthlyHouseholdExpenses = monthlyHouseholdExpenses; }
    public BigDecimal getExistingMonthlyEmi() { return existingMonthlyEmi; }
    public void setExistingMonthlyEmi(BigDecimal existingMonthlyEmi) { this.existingMonthlyEmi = existingMonthlyEmi; }
    public BigDecimal getRequestedLoanAmount() { return requestedLoanAmount; }
    public void setRequestedLoanAmount(BigDecimal requestedLoanAmount) { this.requestedLoanAmount = requestedLoanAmount; }
    public BigDecimal getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(BigDecimal annualInterestRate) { this.annualInterestRate = annualInterestRate; }
    public int getRepaymentMonths() { return repaymentMonths; }
    public void setRepaymentMonths(int repaymentMonths) { this.repaymentMonths = repaymentMonths; }
}
