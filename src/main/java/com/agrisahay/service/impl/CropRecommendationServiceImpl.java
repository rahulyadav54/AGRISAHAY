package com.agrisahay.service.impl;

import com.agrisahay.dto.CropRecommendationRequest;
import com.agrisahay.dto.CropRecommendationResponse;
import com.agrisahay.entity.*;
import com.agrisahay.exception.ResourceNotFoundException;
import com.agrisahay.exception.UnauthorizedException;
import com.agrisahay.repository.*;
import com.agrisahay.security.SecurityUtils;
import com.agrisahay.service.ActivityLogService;
import com.agrisahay.service.CropRecommendationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CropRecommendationServiceImpl implements CropRecommendationService {

    private final CropDetailRepository cropRepository;
    private final CropSuitabilityRuleRepository ruleRepository;
    private final LandDetailRepository landRepository;
    private final SoilDetailRepository soilRepository;
    private final CropRecommendationRepository recommendationRepository;
    private final SecurityUtils securityUtils;
    private final ActivityLogService activityLogService;

    public CropRecommendationServiceImpl(CropDetailRepository cropRepository,
                                         CropSuitabilityRuleRepository ruleRepository,
                                         LandDetailRepository landRepository,
                                         SoilDetailRepository soilRepository,
                                         CropRecommendationRepository recommendationRepository,
                                         SecurityUtils securityUtils,
                                         ActivityLogService activityLogService) {
        this.cropRepository = cropRepository;
        this.ruleRepository = ruleRepository;
        this.landRepository = landRepository;
        this.soilRepository = soilRepository;
        this.recommendationRepository = recommendationRepository;
        this.securityUtils = securityUtils;
        this.activityLogService = activityLogService;
    }

    @Override
    public List<CropDetail> getAllActiveCrops() {
        return cropRepository.findByActiveTrueOrderByCropNameAsc();
    }

    @Override
    public CropDetail getCropById(Long id) {
        return cropRepository.findById(id)
                .filter(CropDetail::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found"));
    }

    @Override
    @Transactional
    public CropRecommendationResponse generateRecommendation(CropRecommendationRequest request) {
        User user = securityUtils.getCurrentUser();
        LandDetail land = landRepository.findById(request.getLandId())
                .filter(LandDetail::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Land record not found"));
        if (!land.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You do not have permission to access this land record");
        }

        SoilDetail latestSoil = soilRepository.findTopByLandIdOrderByCreatedAtDesc(land.getId()).orElse(null);
        List<String> missingNotes = new ArrayList<>();
        if (latestSoil == null) {
            missingNotes.add("No soil record found for this land. Soil compatibility and pH could not be evaluated.");
        } else if (latestSoil.getSoilPh() == null) {
            missingNotes.add("Soil pH is not recorded; pH compatibility was skipped.");
        }

        CropRecommendation rec = new CropRecommendation();
        rec.setUser(user);
        rec.setLand(land);
        rec.setSeason(request.getSeason().trim());
        rec.setWaterAvailability(request.getWaterAvailability().trim().toUpperCase());
        rec.setPreferences(request.getPreferences());
        rec.setIncompleteInputsNote(missingNotes.isEmpty() ? null : String.join(" ", missingNotes));

        List<CropDetail> activeCrops = cropRepository.findByActiveTrueOrderByCropNameAsc();
        List<RecommendationDetail> scoredDetails = new ArrayList<>();

        for (CropDetail crop : activeCrops) {
            CropSuitabilityRule rule = ruleRepository.findByCropIdAndActiveTrue(crop.getId())
                    .orElseGet(CropSuitabilityRule::new);

            int score = 0;
            List<String> supporting = new ArrayList<>();
            List<String> limiting = new ArrayList<>();

            // 1. Soil compatibility
            if (latestSoil != null && containsIgnoreCase(crop.getSuitableSoilTypes(), latestSoil.getSoilType())) {
                score += rule.getSoilWeight();
                supporting.add("Soil type (" + latestSoil.getSoilType() + ") matches");
            } else if (latestSoil != null) {
                limiting.add("Soil type (" + latestSoil.getSoilType() + ") is outside preferred: " + crop.getSuitableSoilTypes());
            } else {
                limiting.add("Soil type unknown");
            }

            // 2. Soil pH compatibility
            if (latestSoil != null && latestSoil.getSoilPh() != null && crop.getMinPh() != null && crop.getMaxPh() != null) {
                BigDecimal ph = latestSoil.getSoilPh();
                if (ph.compareTo(crop.getMinPh()) >= 0 && ph.compareTo(crop.getMaxPh()) <= 0) {
                    score += rule.getPhWeight();
                    supporting.add("Soil pH (" + ph + ") is within optimal range (" + crop.getMinPh() + "-" + crop.getMaxPh() + ")");
                } else {
                    limiting.add("Soil pH (" + ph + ") is outside optimal range (" + crop.getMinPh() + "-" + crop.getMaxPh() + ")");
                }
            } else {
                limiting.add("Soil pH not available for evaluation");
            }

            // 3. Seasonal compatibility
            if (containsIgnoreCase(crop.getSuitableSeasons(), request.getSeason())) {
                score += rule.getSeasonWeight();
                supporting.add("Suitable for " + request.getSeason() + " season");
            } else {
                limiting.add("Preferred seasons are " + crop.getSuitableSeasons());
            }

            // 4. Water compatibility
            if (isWaterCompatible(request.getWaterAvailability(), crop.getWaterRequirement())) {
                score += rule.getWaterWeight();
                supporting.add("Water availability (" + request.getWaterAvailability() + ") meets crop requirement (" + crop.getWaterRequirement() + ")");
            } else {
                limiting.add("Requires " + crop.getWaterRequirement() + " water availability");
            }

            // 5. Regional suitability
            if ("ALL".equalsIgnoreCase(crop.getSuitableRegions().trim())
                    || containsIgnoreCase(crop.getSuitableRegions(), land.getState())) {
                score += rule.getRegionWeight();
                supporting.add("Suitable for " + land.getState() + " region");
            } else {
                limiting.add("Primarily grown in: " + crop.getSuitableRegions());
            }

            RecommendationDetail detail = new RecommendationDetail();
            detail.setRecommendation(rec);
            detail.setCrop(crop);
            detail.setSuitabilityScore(score);
            detail.setSupportingFactors(String.join("; ", supporting));
            detail.setLimitingFactors(String.join("; ", limiting));
            detail.setConsiderations("Rule-based engineering score (not an AI prediction or yield guarantee). Verify local agricultural extension advice.");
            scoredDetails.add(detail);
        }

        scoredDetails.sort(Comparator.comparingInt(RecommendationDetail::getSuitabilityScore).reversed());
        rec.setDetails(scoredDetails);
        rec = recommendationRepository.save(rec);

        activityLogService.log(user.getId(), "CROP_RECOMMENDATION", "Generated crop recommendation for " + land.getLandName());
        return toResponse(rec);
    }

    @Override
    public List<CropRecommendationResponse> getRecommendationHistory() {
        User user = securityUtils.getCurrentUser();
        return recommendationRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toResponse).toList();
    }

    @Override
    public CropRecommendationResponse getRecommendationById(Long id) {
        User user = securityUtils.getCurrentUser();
        CropRecommendation rec = recommendationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recommendation not found"));
        if (!rec.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You do not have permission to view this recommendation");
        }
        return toResponse(rec);
    }

    private boolean containsIgnoreCase(String csv, String target) {
        if (csv == null || target == null) return false;
        for (String part : csv.split(",")) {
            if (part.trim().equalsIgnoreCase(target.trim())) {
                return true;
            }
        }
        return false;
    }

    private boolean isWaterCompatible(String available, String required) {
        int availRank = waterRank(available);
        int reqRank = waterRank(required);
        return availRank >= reqRank;
    }

    private int waterRank(String level) {
        if (level == null) return 1;
        return switch (level.trim().toUpperCase()) {
            case "HIGH" -> 3;
            case "MEDIUM" -> 2;
            default -> 1;
        };
    }

    private CropRecommendationResponse toResponse(CropRecommendation rec) {
        CropRecommendationResponse res = new CropRecommendationResponse();
        res.setId(rec.getId());
        res.setLandId(rec.getLand().getId());
        res.setLandName(rec.getLand().getLandName());
        res.setSeason(rec.getSeason());
        res.setWaterAvailability(rec.getWaterAvailability());
        res.setIncompleteInputsNote(rec.getIncompleteInputsNote());
        res.setCreatedAt(rec.getCreatedAt());
        res.setRecommendations(rec.getDetails().stream().map(d -> {
            CropRecommendationResponse.RecommendedCropItem item = new CropRecommendationResponse.RecommendedCropItem();
            CropDetail c = d.getCrop();
            item.setCropId(c.getId());
            item.setCropName(c.getCropName());
            item.setCropCategory(c.getCropCategory());
            item.setSuitabilityScore(d.getSuitabilityScore());
            item.setWaterRequirement(c.getWaterRequirement());
            item.setSuitableSeasons(c.getSuitableSeasons());
            item.setDurationDays(c.getDurationDays());
            item.setReferenceYieldRange(c.getReferenceYieldRange());
            item.setReferenceSource(c.getReferenceSource());
            item.setLastVerifiedDate(c.getLastVerifiedDate());
            item.setSupportingFactors(d.getSupportingFactors());
            item.setLimitingFactors(d.getLimitingFactors());
            item.setConsiderations(d.getConsiderations());
            return item;
        }).toList());
        return res;
    }
}
