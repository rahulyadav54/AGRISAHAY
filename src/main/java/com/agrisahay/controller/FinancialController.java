package com.agrisahay.controller;

import com.agrisahay.dto.*;
import com.agrisahay.service.FinancialService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasRole('FARMER')")
public class FinancialController {

    private final FinancialService financialService;

    public FinancialController(FinancialService financialService) {
        this.financialService = financialService;
    }

    @PostMapping("/loans/estimate")
    public ResponseEntity<ApiResponse<LoanEstimateResponse>> estimateLoan(@Valid @RequestBody LoanEstimateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Loan estimation calculated", financialService.estimateLoan(request)));
    }

    @GetMapping("/loans/history")
    public ResponseEntity<ApiResponse<List<LoanEstimateResponse>>> loanHistory() {
        return ResponseEntity.ok(ApiResponse.ok(financialService.getLoanHistory()));
    }

    @GetMapping("/loans/{id}")
    public ResponseEntity<ApiResponse<LoanEstimateResponse>> getLoan(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(financialService.getLoanById(id)));
    }

    @PostMapping("/farm-calculations")
    public ResponseEntity<ApiResponse<FarmCalculationResponse>> calculateFarm(@Valid @RequestBody FarmCalculationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Farm calculation completed", financialService.calculateFarmProfit(request)));
    }

    @GetMapping("/farm-calculations/history")
    public ResponseEntity<ApiResponse<List<FarmCalculationResponse>>> farmHistory() {
        return ResponseEntity.ok(ApiResponse.ok(financialService.getFarmCalculationHistory()));
    }

    @GetMapping("/farm-calculations/{id}")
    public ResponseEntity<ApiResponse<FarmCalculationResponse>> getFarmCalc(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(financialService.getFarmCalculationById(id)));
    }
}
