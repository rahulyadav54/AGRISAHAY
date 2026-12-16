package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import com.agrisahay.entity.*;
import com.agrisahay.exception.ResourceNotFoundException;
import com.agrisahay.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserRepository userRepository;
    private final FarmerProfileRepository profileRepository;
    private final LandDetailRepository landRepository;
    private final CropDetailRepository cropRepository;
    private final CropSuitabilityRuleRepository cropRuleRepository;
    private final GovernmentSchemeRepository schemeRepository;
    private final SchemeEligibilityRuleRepository schemeRuleRepository;
    private final CropRecommendationRepository recommendationRepository;
    private final RecommendationDetailRepository recommendationDetailRepository;
    private final LoanEstimationRepository loanRepository;
    private final FarmCalculationRepository farmCalcRepository;
    private final ActivityLogRepository activityLogRepository;

    public AdminController(UserRepository userRepository,
                           FarmerProfileRepository profileRepository,
                           LandDetailRepository landRepository,
                           CropDetailRepository cropRepository,
                           CropSuitabilityRuleRepository cropRuleRepository,
                           GovernmentSchemeRepository schemeRepository,
                           SchemeEligibilityRuleRepository schemeRuleRepository,
                           CropRecommendationRepository recommendationRepository,
                           RecommendationDetailRepository recommendationDetailRepository,
                           LoanEstimationRepository loanRepository,
                           FarmCalculationRepository farmCalcRepository,
                           ActivityLogRepository activityLogRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.landRepository = landRepository;
        this.cropRepository = cropRepository;
        this.cropRuleRepository = cropRuleRepository;
        this.schemeRepository = schemeRepository;
        this.schemeRuleRepository = schemeRuleRepository;
        this.recommendationRepository = recommendationRepository;
        this.recommendationDetailRepository = recommendationDetailRepository;
        this.loanRepository = loanRepository;
        this.farmCalcRepository = farmCalcRepository;
        this.activityLogRepository = activityLogRepository;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Object>>> dashboard() {
        return ResponseEntity.ok(ApiResponse.ok(Map.of(
                "totalFarmers", userRepository.countByRole(Role.FARMER),
                "activeFarmers", userRepository.countByRoleAndActiveTrue(Role.FARMER),
                "totalLandRecords", landRepository.countByActiveTrue(),
                "totalActiveCrops", cropRepository.countByActiveTrue(),
                "totalActiveSchemes", schemeRepository.countByActiveTrue(),
                "totalRecommendations", recommendationRepository.count(),
                "totalFinancialCalculations", loanRepository.count() + farmCalcRepository.count()
        )));
    }

    @GetMapping("/farmers")
    public ResponseEntity<ApiResponse<Page<Map<String, Object>>>> listFarmers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<User> farmers = userRepository.findByRole(Role.FARMER, PageRequest.of(page, size));
        Page<Map<String, Object>> result = farmers.map(u -> Map.of(
                "id", u.getId(),
                "fullName", u.getFullName(),
                "email", u.getEmail(),
                "mobileNumber", u.getMobileNumber(),
                "active", u.isActive(),
                "createdAt", u.getCreatedAt()
        ));
        return ResponseEntity.ok(ApiResponse.ok(result));
    }

    @PutMapping("/farmers/{id}/status")
    public ResponseEntity<ApiResponse<Void>> updateFarmerStatus(@PathVariable Long id, @RequestParam boolean active) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Farmer not found"));
        user.setActive(active);
        userRepository.save(user);
        return ResponseEntity.ok(ApiResponse.ok("Farmer status updated", null));
    }

    @PostMapping("/crops")
    public ResponseEntity<ApiResponse<CropDetail>> createCrop(@RequestBody CropDetail crop) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Crop created", cropRepository.save(crop)));
    }

    @PutMapping("/crops/{id}")
    public ResponseEntity<ApiResponse<CropDetail>> updateCrop(@PathVariable Long id, @RequestBody CropDetail updated) {
        CropDetail existing = cropRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found"));
        existing.setCropName(updated.getCropName());
        existing.setCropCategory(updated.getCropCategory());
        existing.setSuitableSoilTypes(updated.getSuitableSoilTypes());
        existing.setMinPh(updated.getMinPh());
        existing.setMaxPh(updated.getMaxPh());
        existing.setSuitableRegions(updated.getSuitableRegions());
        existing.setSuitableSeasons(updated.getSuitableSeasons());
        existing.setWaterRequirement(updated.getWaterRequirement());
        existing.setDurationDays(updated.getDurationDays());
        existing.setReferenceYieldRange(updated.getReferenceYieldRange());
        existing.setReferenceSource(updated.getReferenceSource());
        existing.setLastVerifiedDate(updated.getLastVerifiedDate());
        existing.setActive(updated.isActive());
        return ResponseEntity.ok(ApiResponse.ok("Crop updated", cropRepository.save(existing)));
    }

    @DeleteMapping("/crops/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCrop(@PathVariable Long id) {
        CropDetail existing = cropRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found"));
        existing.setActive(false);
        cropRepository.save(existing);
        return ResponseEntity.ok(ApiResponse.ok("Crop deactivated", null));
    }

    @PostMapping("/crop-rules")
    public ResponseEntity<ApiResponse<CropSuitabilityRule>> saveCropRule(@RequestBody CropSuitabilityRule rule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Crop rule saved", cropRuleRepository.save(rule)));
    }

    @PostMapping("/schemes")
    public ResponseEntity<ApiResponse<GovernmentScheme>> createScheme(@RequestBody GovernmentScheme scheme) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Scheme created", schemeRepository.save(scheme)));
    }

    @PutMapping("/schemes/{id}")
    public ResponseEntity<ApiResponse<GovernmentScheme>> updateScheme(@PathVariable Long id, @RequestBody GovernmentScheme updated) {
        GovernmentScheme existing = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found"));
        existing.setSchemeName(updated.getSchemeName());
        existing.setDescription(updated.getDescription());
        existing.setAuthority(updated.getAuthority());
        existing.setCategory(updated.getCategory());
        existing.setStateApplicability(updated.getStateApplicability());
        existing.setBenefits(updated.getBenefits());
        existing.setOfficialUrl(updated.getOfficialUrl());
        existing.setOfficialSource(updated.getOfficialSource());
        existing.setVerificationDate(updated.getVerificationDate());
        existing.setActive(updated.isActive());
        return ResponseEntity.ok(ApiResponse.ok("Scheme updated", schemeRepository.save(existing)));
    }

    @DeleteMapping("/schemes/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteScheme(@PathVariable Long id) {
        GovernmentScheme existing = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found"));
        existing.setActive(false);
        schemeRepository.save(existing);
        return ResponseEntity.ok(ApiResponse.ok("Scheme deactivated", null));
    }

    @PostMapping("/scheme-rules")
    public ResponseEntity<ApiResponse<SchemeEligibilityRule>> saveSchemeRule(@RequestBody SchemeEligibilityRule rule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Scheme rule saved", schemeRuleRepository.save(rule)));
    }

    @GetMapping("/reports")
    public ResponseEntity<ApiResponse<Map<String, Object>>> reports() {
        List<Object[]> farmersByState = profileRepository.countFarmersByState();
        List<Object[]> landsByDistrict = landRepository.countLandsByDistrict();
        List<Object[]> popularCrops = recommendationDetailRepository.countPopularRecommendedCrops();
        return ResponseEntity.ok(ApiResponse.ok(Map.of(
                "farmersByState", farmersByState,
                "landsByDistrict", landsByDistrict,
                "popularRecommendedCrops", popularCrops
        )));
    }

    @GetMapping("/activity-logs")
    public ResponseEntity<ApiResponse<Page<ActivityLog>>> activityLogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "25") int size) {
        return ResponseEntity.ok(ApiResponse.ok(activityLogRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size))));
    }
}
