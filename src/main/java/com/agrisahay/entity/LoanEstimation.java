package com.agrisahay.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "loan_estimations", indexes = {
    @Index(name = "idx_loan_user_id", columnList = "user_id")
})
public class LoanEstimation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "annual_household_income", precision = 14, scale = 2)
    private BigDecimal annualHouseholdIncome;

    @Column(name = "annual_agricultural_income", precision = 14, scale = 2)
    private BigDecimal annualAgriculturalIncome;

    @Column(name = "monthly_household_income", precision = 14, scale = 2)
    private BigDecimal monthlyHouseholdIncome;

    @Column(name = "monthly_household_expenses", precision = 14, scale = 2)
    private BigDecimal monthlyHouseholdExpenses;

    @Column(name = "existing_monthly_emi", precision = 14, scale = 2)
    private BigDecimal existingMonthlyEmi;

    @Column(name = "requested_loan_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal requestedLoanAmount;

    @Column(name = "annual_interest_rate", nullable = false, precision = 6, scale = 2)
    private BigDecimal annualInterestRate;

    @Column(name = "repayment_months", nullable = false)
    private int repaymentMonths;

    @Column(name = "monthly_emi", nullable = false, precision = 14, scale = 2)
    private BigDecimal monthlyEmi;

    @Column(name = "total_repayment", nullable = false, precision = 14, scale = 2)
    private BigDecimal totalRepayment;

    @Column(name = "total_interest", nullable = false, precision = 14, scale = 2)
    private BigDecimal totalInterest;

    @Column(name = "monthly_surplus_after_emi", precision = 14, scale = 2)
    private BigDecimal monthlySurplusAfterEmi;

    @Column(name = "debt_to_income_ratio", precision = 6, scale = 2)
    private BigDecimal debtToIncomeRatio;

    @Column(name = "affordability_indicator", nullable = false, length = 30)
    private String affordabilityIndicator;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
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
}
