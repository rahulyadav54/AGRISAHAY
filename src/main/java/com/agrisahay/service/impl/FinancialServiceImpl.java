package com.agrisahay.service.impl;

import com.agrisahay.dto.*;
import com.agrisahay.entity.*;
import com.agrisahay.exception.ResourceNotFoundException;
import com.agrisahay.exception.UnauthorizedException;
import com.agrisahay.repository.FarmCalculationRepository;
import com.agrisahay.repository.LandDetailRepository;
import com.agrisahay.repository.LoanEstimationRepository;
import com.agrisahay.security.SecurityUtils;
import com.agrisahay.service.ActivityLogService;
import com.agrisahay.service.FinancialService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

@Service
public class FinancialServiceImpl implements FinancialService {

    private static final String LOAN_DISCLAIMER = "Indicative estimate only. This does not constitute official bank eligibility or loan approval.";
    private static final String FARM_DISCLAIMER = "Estimates are based on user-entered assumptions. Market prices and actual yields may vary.";

    private final LoanEstimationRepository loanRepository;
    private final FarmCalculationRepository farmCalcRepository;
    private final LandDetailRepository landRepository;
    private final SecurityUtils securityUtils;
    private final ActivityLogService activityLogService;

    public FinancialServiceImpl(LoanEstimationRepository loanRepository,
                                FarmCalculationRepository farmCalcRepository,
                                LandDetailRepository landRepository,
                                SecurityUtils securityUtils,
                                ActivityLogService activityLogService) {
        this.loanRepository = loanRepository;
        this.farmCalcRepository = farmCalcRepository;
        this.landRepository = landRepository;
        this.securityUtils = securityUtils;
        this.activityLogService = activityLogService;
    }

    @Override
    @Transactional
    public LoanEstimateResponse estimateLoan(LoanEstimateRequest req) {
        User user = securityUtils.getCurrentUser();

        BigDecimal principal = req.getRequestedLoanAmount();
        BigDecimal annualRate = req.getAnnualInterestRate();
        int n = req.getRepaymentMonths();

        BigDecimal monthlyEmi;
        if (annualRate.compareTo(BigDecimal.ZERO) == 0) {
            monthlyEmi = principal.divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP);
        } else {
            BigDecimal r = annualRate.divide(BigDecimal.valueOf(1200), 10, RoundingMode.HALF_UP);
            BigDecimal onePlusR = BigDecimal.ONE.add(r);
            BigDecimal pow = onePlusR.pow(n, MathContext.DECIMAL128);
            BigDecimal numerator = principal.multiply(r).multiply(pow);
            BigDecimal denominator = pow.subtract(BigDecimal.ONE);
            monthlyEmi = numerator.divide(denominator, 2, RoundingMode.HALF_UP);
        }

        BigDecimal totalRepayment = monthlyEmi.multiply(BigDecimal.valueOf(n)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalInterest = totalRepayment.subtract(principal).setScale(2, RoundingMode.HALF_UP);

        BigDecimal effectiveMonthlyIncome = nonNull(req.getMonthlyHouseholdIncome());
        if (effectiveMonthlyIncome.compareTo(BigDecimal.ZERO) == 0) {
            BigDecimal totalAnnual = nonNull(req.getAnnualHouseholdIncome()).add(nonNull(req.getAnnualAgriculturalIncome()));
            effectiveMonthlyIncome = totalAnnual.divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
        }

        BigDecimal totalMonthlyCommitments = nonNull(req.getMonthlyHouseholdExpenses())
                .add(nonNull(req.getExistingMonthlyEmi()))
                .add(monthlyEmi);
        BigDecimal surplusAfterEmi = effectiveMonthlyIncome.subtract(totalMonthlyCommitments).setScale(2, RoundingMode.HALF_UP);

        BigDecimal dti = BigDecimal.ZERO;
        if (effectiveMonthlyIncome.compareTo(BigDecimal.ZERO) > 0) {
            dti = nonNull(req.getExistingMonthlyEmi()).add(monthlyEmi)
                    .divide(effectiveMonthlyIncome, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        String indicator;
        if (effectiveMonthlyIncome.compareTo(BigDecimal.ZERO) == 0) {
            indicator = "INCOME_NOT_PROVIDED";
        } else if (surplusAfterEmi.compareTo(BigDecimal.ZERO) > 0 && dti.compareTo(BigDecimal.valueOf(40)) <= 0) {
            indicator = "COMFORTABLE";
        } else if (surplusAfterEmi.compareTo(BigDecimal.ZERO) >= 0 && dti.compareTo(BigDecimal.valueOf(55)) <= 0) {
            indicator = "MODERATE";
        } else {
            indicator = "STRAINED";
        }

        LoanEstimation entity = new LoanEstimation();
        entity.setUser(user);
        entity.setAnnualHouseholdIncome(req.getAnnualHouseholdIncome());
        entity.setAnnualAgriculturalIncome(req.getAnnualAgriculturalIncome());
        entity.setMonthlyHouseholdIncome(effectiveMonthlyIncome);
        entity.setMonthlyHouseholdExpenses(req.getMonthlyHouseholdExpenses());
        entity.setExistingMonthlyEmi(req.getExistingMonthlyEmi());
        entity.setRequestedLoanAmount(principal);
        entity.setAnnualInterestRate(annualRate);
        entity.setRepaymentMonths(n);
        entity.setMonthlyEmi(monthlyEmi);
        entity.setTotalRepayment(totalRepayment);
        entity.setTotalInterest(totalInterest);
        entity.setMonthlySurplusAfterEmi(surplusAfterEmi);
        entity.setDebtToIncomeRatio(dti);
        entity.setAffordabilityIndicator(indicator);

        entity = loanRepository.save(entity);
        activityLogService.log(user.getId(), "LOAN_ESTIMATED", "Estimated loan of " + principal + " for " + n + " months");
        return toLoanResponse(entity);
    }

    @Override
    public List<LoanEstimateResponse> getLoanHistory() {
        User user = securityUtils.getCurrentUser();
        return loanRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toLoanResponse).toList();
    }

    @Override
    public LoanEstimateResponse getLoanById(Long id) {
        User user = securityUtils.getCurrentUser();
        LoanEstimation entity = loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan estimation not found"));
        if (!entity.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("Access denied to this loan estimation");
        }
        return toLoanResponse(entity);
    }

    @Override
    @Transactional
    public FarmCalculationResponse calculateFarmProfit(FarmCalculationRequest req) {
        User user = securityUtils.getCurrentUser();
        LandDetail land = null;
        if (req.getLandId() != null) {
            land = landRepository.findById(req.getLandId())
                    .filter(LandDetail::isActive)
                    .orElseThrow(() -> new ResourceNotFoundException("Land record not found"));
            if (!land.getUser().getId().equals(user.getId())) {
                throw new UnauthorizedException("Access denied to this land record");
            }
        }

        FarmExpense expense = new FarmExpense();
        expense.setSeedCost(nonNull(req.getSeedCost()));
        expense.setFertilizerCost(nonNull(req.getFertilizerCost()));
        expense.setPesticideCost(nonNull(req.getPesticideCost()));
        expense.setLabourCost(nonNull(req.getLabourCost()));
        expense.setIrrigationCost(nonNull(req.getIrrigationCost()));
        expense.setMachineryRental(nonNull(req.getMachineryRental()));
        expense.setTransportationCost(nonNull(req.getTransportationCost()));
        expense.setOtherExpenses(nonNull(req.getOtherExpenses()));

        BigDecimal totalCost = expense.getSeedCost()
                .add(expense.getFertilizerCost())
                .add(expense.getPesticideCost())
                .add(expense.getLabourCost())
                .add(expense.getIrrigationCost())
                .add(expense.getMachineryRental())
                .add(expense.getTransportationCost())
                .add(expense.getOtherExpenses())
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal expectedRevenue = req.getExpectedYield()
                .multiply(req.getExpectedSellingPrice())
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal profitOrLoss = expectedRevenue.subtract(totalCost).setScale(2, RoundingMode.HALF_UP);

        BigDecimal profitMargin = BigDecimal.ZERO;
        if (expectedRevenue.compareTo(BigDecimal.ZERO) > 0) {
            profitMargin = profitOrLoss.divide(expectedRevenue, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100))
                    .setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal breakEvenPrice = BigDecimal.ZERO;
        if (req.getExpectedYield().compareTo(BigDecimal.ZERO) > 0) {
            breakEvenPrice = totalCost.divide(req.getExpectedYield(), 2, RoundingMode.HALF_UP);
        }

        FarmCalculation calc = new FarmCalculation();
        calc.setUser(user);
        calc.setLand(land);
        calc.setExpense(expense);
        calc.setCropName(req.getCropName().trim());
        calc.setCultivatedArea(req.getCultivatedArea());
        calc.setTotalCost(totalCost);
        calc.setExpectedYield(req.getExpectedYield());
        calc.setExpectedSellingPrice(req.getExpectedSellingPrice());
        calc.setExpectedRevenue(expectedRevenue);
        calc.setEstimatedProfitOrLoss(profitOrLoss);
        calc.setProfitMarginPercent(profitMargin);
        calc.setBreakEvenPrice(breakEvenPrice);
        calc.setCurrency(req.getCurrency() != null ? req.getCurrency().trim().toUpperCase() : "INR");

        calc = farmCalcRepository.save(calc);
        activityLogService.log(user.getId(), "FARM_CALCULATION", "Calculated farm cost & profit for " + calc.getCropName());
        return toFarmResponse(calc);
    }

    @Override
    public List<FarmCalculationResponse> getFarmCalculationHistory() {
        User user = securityUtils.getCurrentUser();
        return farmCalcRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toFarmResponse).toList();
    }

    @Override
    public FarmCalculationResponse getFarmCalculationById(Long id) {
        User user = securityUtils.getCurrentUser();
        FarmCalculation calc = farmCalcRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Farm calculation not found"));
        if (!calc.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("Access denied to this calculation");
        }
        return toFarmResponse(calc);
    }

    private BigDecimal nonNull(BigDecimal val) {
        return val != null ? val : BigDecimal.ZERO;
    }

    private LoanEstimateResponse toLoanResponse(LoanEstimation e) {
        LoanEstimateResponse r = new LoanEstimateResponse();
        r.setId(e.getId());
        r.setRequestedLoanAmount(e.getRequestedLoanAmount());
        r.setAnnualInterestRate(e.getAnnualInterestRate());
        r.setRepaymentMonths(e.getRepaymentMonths());
        r.setMonthlyEmi(e.getMonthlyEmi());
        r.setTotalRepayment(e.getTotalRepayment());
        r.setTotalInterest(e.getTotalInterest());
        r.setMonthlySurplusAfterEmi(e.getMonthlySurplusAfterEmi());
        r.setDebtToIncomeRatio(e.getDebtToIncomeRatio());
        r.setAffordabilityIndicator(e.getAffordabilityIndicator());
        r.setAdvisoryDisclaimer(LOAN_DISCLAIMER);
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    private FarmCalculationResponse toFarmResponse(FarmCalculation c) {
        FarmCalculationResponse r = new FarmCalculationResponse();
        r.setId(c.getId());
        r.setLandId(c.getLand() != null ? c.getLand().getId() : null);
        r.setCropName(c.getCropName());
        r.setCultivatedArea(c.getCultivatedArea());
        r.setTotalCost(c.getTotalCost());
        r.setCostPerUnitArea(c.getTotalCost().divide(c.getCultivatedArea(), 2, RoundingMode.HALF_UP));
        r.setExpectedYield(c.getExpectedYield());
        r.setExpectedSellingPrice(c.getExpectedSellingPrice());
        r.setExpectedRevenue(c.getExpectedRevenue());
        r.setRevenuePerUnitArea(c.getExpectedRevenue().divide(c.getCultivatedArea(), 2, RoundingMode.HALF_UP));
        r.setEstimatedProfitOrLoss(c.getEstimatedProfitOrLoss());
        r.setProfitMarginPercent(c.getProfitMarginPercent());
        r.setBreakEvenPrice(c.getBreakEvenPrice());
        r.setCurrency(c.getCurrency());
        FarmExpense e = c.getExpense();
        r.setSeedCost(e.getSeedCost());
        r.setFertilizerCost(e.getFertilizerCost());
        r.setPesticideCost(e.getPesticideCost());
        r.setLabourCost(e.getLabourCost());
        r.setIrrigationCost(e.getIrrigationCost());
        r.setMachineryRental(e.getMachineryRental());
        r.setTransportationCost(e.getTransportationCost());
        r.setOtherExpenses(e.getOtherExpenses());
        r.setAdvisoryDisclaimer(FARM_DISCLAIMER);
        r.setCreatedAt(c.getCreatedAt());
        return r;
    }
}
