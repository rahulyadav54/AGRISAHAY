package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import com.agrisahay.dto.CropRecommendationRequest;
import com.agrisahay.dto.CropRecommendationResponse;
import com.agrisahay.entity.CropDetail;
import com.agrisahay.service.CropRecommendationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/crops")
public class CropController {

    private final CropRecommendationService cropService;

    public CropController(CropRecommendationService cropService) {
        this.cropService = cropService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CropDetail>>> getAllCrops() {
        return ResponseEntity.ok(ApiResponse.ok(cropService.getAllActiveCrops()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CropDetail>> getCrop(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(cropService.getCropById(id)));
    }

    @PostMapping("/recommendations")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<CropRecommendationResponse>> recommend(@Valid @RequestBody CropRecommendationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Crop recommendations generated", cropService.generateRecommendation(request)));
    }

    @GetMapping("/recommendations/history")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<List<CropRecommendationResponse>>> history() {
        return ResponseEntity.ok(ApiResponse.ok(cropService.getRecommendationHistory()));
    }

    @GetMapping("/recommendations/{id}")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<CropRecommendationResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(cropService.getRecommendationById(id)));
    }
}
