package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import com.agrisahay.entity.ActivityLog;
import com.agrisahay.entity.FarmerProfile;
import com.agrisahay.entity.Notification;
import com.agrisahay.entity.User;
import com.agrisahay.repository.*;
import com.agrisahay.security.SecurityUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasRole('FARMER')")
public class DashboardController {

    private final SecurityUtils securityUtils;
    private final FarmerProfileRepository profileRepository;
    private final LandDetailRepository landRepository;
    private final CropRecommendationRepository recommendationRepository;
    private final SchemeMatchRepository schemeMatchRepository;
    private final LoanEstimationRepository loanRepository;
    private final FarmCalculationRepository farmCalcRepository;
    private final ActivityLogRepository activityLogRepository;
    private final NotificationRepository notificationRepository;

    public DashboardController(SecurityUtils securityUtils,
                               FarmerProfileRepository profileRepository,
                               LandDetailRepository landRepository,
                               CropRecommendationRepository recommendationRepository,
                               SchemeMatchRepository schemeMatchRepository,
                               LoanEstimationRepository loanRepository,
                               FarmCalculationRepository farmCalcRepository,
                               ActivityLogRepository activityLogRepository,
                               NotificationRepository notificationRepository) {
        this.securityUtils = securityUtils;
        this.profileRepository = profileRepository;
        this.landRepository = landRepository;
        this.recommendationRepository = recommendationRepository;
        this.schemeMatchRepository = schemeMatchRepository;
        this.loanRepository = loanRepository;
        this.farmCalcRepository = farmCalcRepository;
        this.activityLogRepository = activityLogRepository;
        this.notificationRepository = notificationRepository;
    }

    @GetMapping("/dashboard/overview")
    public ResponseEntity<ApiResponse<Map<String, Object>>> overview() {
        User user = securityUtils.getCurrentUser();
        FarmerProfile profile = profileRepository.findByUserId(user.getId()).orElse(null);
        long landCount = landRepository.countByUserIdAndActiveTrue(user.getId());
        BigDecimal totalAcres = landRepository.sumAreaInAcresByUserId(user.getId());
        long recCount = recommendationRepository.countByUserId(user.getId());
        long eligibleSchemes = schemeMatchRepository.countByUserIdAndEligibilityStatus(user.getId(), "POTENTIALLY_ELIGIBLE");
        long loanCount = loanRepository.countByUserId(user.getId());
        long farmCalcCount = farmCalcRepository.countByUserId(user.getId());

        return ResponseEntity.ok(ApiResponse.ok(Map.of(
                "farmerName", user.getFullName(),
                "profileCompletionPercent", profile != null ? profile.getProfileCompletionPercent() : 0,
                "totalLands", landCount,
                "totalAreaAcres", totalAcres,
                "savedRecommendations", recCount,
                "matchingSchemes", eligibleSchemes,
                "savedLoanEstimates", loanCount,
                "savedFarmCalculations", farmCalcCount
        )));
    }

    @GetMapping("/dashboard/recent-activity")
    public ResponseEntity<ApiResponse<List<ActivityLog>>> recentActivity() {
        User user = securityUtils.getCurrentUser();
        return ResponseEntity.ok(ApiResponse.ok(activityLogRepository.findTop10ByUserIdOrderByCreatedAtDesc(user.getId())));
    }

    @GetMapping("/notifications")
    public ResponseEntity<ApiResponse<List<Notification>>> notifications() {
        User user = securityUtils.getCurrentUser();
        return ResponseEntity.ok(ApiResponse.ok(notificationRepository.findTop15ByUserIdOrderByCreatedAtDesc(user.getId())));
    }
}
