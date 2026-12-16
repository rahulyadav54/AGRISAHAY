package com.agrisahay.service;

import com.agrisahay.dto.*;

import java.util.List;

public interface FinancialService {
    LoanEstimateResponse estimateLoan(LoanEstimateRequest request);
    List<LoanEstimateResponse> getLoanHistory();
    LoanEstimateResponse getLoanById(Long id);

    FarmCalculationResponse calculateFarmProfit(FarmCalculationRequest request);
    List<FarmCalculationResponse> getFarmCalculationHistory();
    FarmCalculationResponse getFarmCalculationById(Long id);
}
