package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import com.agrisahay.dto.SchemeMatchDto;
import com.agrisahay.entity.GovernmentScheme;
import com.agrisahay.service.SchemeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schemes")
public class SchemeController {

    private final SchemeService schemeService;

    public SchemeController(SchemeService schemeService) {
        this.schemeService = schemeService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<GovernmentScheme>>> getAllSchemes() {
        return ResponseEntity.ok(ApiResponse.ok(schemeService.getAllActiveSchemes()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GovernmentScheme>> getScheme(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(schemeService.getSchemeById(id)));
    }

    @PostMapping("/check-eligibility")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<List<SchemeMatchDto>>> checkEligibility() {
        return ResponseEntity.ok(ApiResponse.ok("Eligibility check completed", schemeService.checkEligibility()));
    }

    @GetMapping("/matches")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<List<SchemeMatchDto>>> getMatches() {
        return ResponseEntity.ok(ApiResponse.ok(schemeService.getMyMatches()));
    }

    @GetMapping("/matches/{id}")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<SchemeMatchDto>> getMatchById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(schemeService.getMatchById(id)));
    }
}
