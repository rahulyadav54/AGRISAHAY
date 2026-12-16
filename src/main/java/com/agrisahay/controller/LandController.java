package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import com.agrisahay.dto.LandDto;
import com.agrisahay.dto.SoilDto;
import com.agrisahay.service.LandService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasRole('FARMER')")
public class LandController {

    private final LandService landService;

    public LandController(LandService landService) {
        this.landService = landService;
    }

    @PostMapping("/lands")
    public ResponseEntity<ApiResponse<LandDto>> createLand(@Valid @RequestBody LandDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Land record added successfully", landService.createLand(dto)));
    }

    @GetMapping("/lands")
    public ResponseEntity<ApiResponse<List<LandDto>>> getMyLands() {
        return ResponseEntity.ok(ApiResponse.ok(landService.getMyLands()));
    }

    @GetMapping("/lands/{id}")
    public ResponseEntity<ApiResponse<LandDto>> getLand(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(landService.getLandById(id)));
    }

    @PutMapping("/lands/{id}")
    public ResponseEntity<ApiResponse<LandDto>> updateLand(@PathVariable Long id, @Valid @RequestBody LandDto dto) {
        return ResponseEntity.ok(ApiResponse.ok("Land record updated successfully", landService.updateLand(id, dto)));
    }

    @DeleteMapping("/lands/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteLand(@PathVariable Long id) {
        landService.deleteLand(id);
        return ResponseEntity.ok(ApiResponse.ok("Land record removed", null));
    }

    @PostMapping("/lands/{id}/document")
    public ResponseEntity<ApiResponse<LandDto>> uploadLandDoc(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ApiResponse.ok("Document uploaded successfully", landService.uploadLandDocument(id, file)));
    }

    @PostMapping("/lands/{landId}/soil")
    public ResponseEntity<ApiResponse<SoilDto>> addSoil(@PathVariable Long landId, @Valid @RequestBody SoilDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Soil record added successfully", landService.addSoilRecord(landId, dto)));
    }

    @GetMapping("/lands/{landId}/soil")
    public ResponseEntity<ApiResponse<List<SoilDto>>> getSoilRecords(@PathVariable Long landId) {
        return ResponseEntity.ok(ApiResponse.ok(landService.getSoilRecords(landId)));
    }

    @PutMapping("/soil/{id}")
    public ResponseEntity<ApiResponse<SoilDto>> updateSoil(@PathVariable Long id, @Valid @RequestBody SoilDto dto) {
        return ResponseEntity.ok(ApiResponse.ok("Soil record updated successfully", landService.updateSoilRecord(id, dto)));
    }

    @PostMapping("/soil/{id}/document")
    public ResponseEntity<ApiResponse<SoilDto>> uploadSoilDoc(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(ApiResponse.ok("Soil report uploaded successfully", landService.uploadSoilDocument(id, file)));
    }
}
