package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import com.agrisahay.dto.FarmerProfileDto;
import com.agrisahay.service.FarmerProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/farmers/profile")
@PreAuthorize("hasRole('FARMER')")
public class FarmerProfileController {

    private final FarmerProfileService farmerProfileService;

    public FarmerProfileController(FarmerProfileService farmerProfileService) {
        this.farmerProfileService = farmerProfileService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<FarmerProfileDto>> getProfile() {
        return ResponseEntity.ok(ApiResponse.ok(farmerProfileService.getMyProfile()));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<FarmerProfileDto>> updateProfile(@Valid @RequestBody FarmerProfileDto dto) {
        return ResponseEntity.ok(ApiResponse.ok("Profile updated successfully", farmerProfileService.updateMyProfile(dto)));
    }
}
