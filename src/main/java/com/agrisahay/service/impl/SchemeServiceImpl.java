package com.agrisahay.service.impl;

import com.agrisahay.dto.SchemeMatchDto;
import com.agrisahay.entity.*;
import com.agrisahay.exception.ResourceNotFoundException;
import com.agrisahay.exception.UnauthorizedException;
import com.agrisahay.repository.*;
import com.agrisahay.security.SecurityUtils;
import com.agrisahay.service.ActivityLogService;
import com.agrisahay.service.SchemeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class SchemeServiceImpl implements SchemeService {

    private final GovernmentSchemeRepository schemeRepository;
    private final SchemeEligibilityRuleRepository ruleRepository;
    private final SchemeMatchRepository matchRepository;
    private final FarmerProfileRepository profileRepository;
    private final LandDetailRepository landRepository;
    private final SecurityUtils securityUtils;
    private final ActivityLogService activityLogService;

    public SchemeServiceImpl(GovernmentSchemeRepository schemeRepository,
                             SchemeEligibilityRuleRepository ruleRepository,
                             SchemeMatchRepository matchRepository,
                             FarmerProfileRepository profileRepository,
                             LandDetailRepository landRepository,
                             SecurityUtils securityUtils,
                             ActivityLogService activityLogService) {
        this.schemeRepository = schemeRepository;
        this.ruleRepository = ruleRepository;
        this.matchRepository = matchRepository;
        this.profileRepository = profileRepository;
        this.landRepository = landRepository;
        this.securityUtils = securityUtils;
        this.activityLogService = activityLogService;
    }

    @Override
    public List<GovernmentScheme> getAllActiveSchemes() {
        return schemeRepository.findByActiveTrueOrderBySchemeNameAsc();
    }

    @Override
    public GovernmentScheme getSchemeById(Long id) {
        return schemeRepository.findById(id)
                .filter(GovernmentScheme::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Government scheme not found"));
    }

    @Override
    @Transactional
    public List<SchemeMatchDto> checkEligibility() {
        User user = securityUtils.getCurrentUser();
        FarmerProfile profile = profileRepository.findByUserId(user.getId()).orElse(null);
        List<LandDetail> lands = landRepository.findByUserIdAndActiveTrueOrderByCreatedAtDesc(user.getId());
        BigDecimal totalLandAcres = landRepository.sumAreaInAcresByUserId(user.getId());

        matchRepository.deleteByUserId(user.getId());

        List<GovernmentScheme> schemes = schemeRepository.findByActiveTrueOrderBySchemeNameAsc();
        List<SchemeMatchDto> results = new ArrayList<>();

        for (GovernmentScheme scheme : schemes) {
            List<SchemeEligibilityRule> rules = ruleRepository.findBySchemeIdAndActiveTrue(scheme.getId());
            SchemeMatch match = evaluateScheme(user, profile, lands, totalLandAcres, scheme, rules);
            match = matchRepository.save(match);
            results.add(toDto(match));
        }

        activityLogService.log(user.getId(), "SCHEME_ELIGIBILITY_CHECK", "Checked eligibility across " + schemes.size() + " schemes");
        return results;
    }

    @Override
    public List<SchemeMatchDto> getMyMatches() {
        User user = securityUtils.getCurrentUser();
        return matchRepository.findByUserIdOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toDto).toList();
    }

    @Override
    public SchemeMatchDto getMatchById(Long id) {
        User user = securityUtils.getCurrentUser();
        SchemeMatch match = matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme match not found"));
        if (!match.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You do not have permission to view this scheme match");
        }
        return toDto(match);
    }

    private SchemeMatch evaluateScheme(User user, FarmerProfile profile, List<LandDetail> lands,
                                       BigDecimal totalLandAcres, GovernmentScheme scheme,
                                       List<SchemeEligibilityRule> rules) {
        List<String> satisfied = new ArrayList<>();
        List<String> unverified = new ArrayList<>();
        List<String> unsatisfied = new ArrayList<>();

        if (rules.isEmpty()) {
            unverified.add("No automated eligibility rules configured; please verify criteria on the official portal.");
        } else {
            SchemeEligibilityRule rule = rules.get(0);

            // State check
            if ("ALL".equalsIgnoreCase(rule.getApplicableState())
                    || (profile != null && rule.getApplicableState().equalsIgnoreCase(profile.getState()))) {
                satisfied.add("State applicability matched (" + rule.getApplicableState() + ")");
            } else if (profile == null) {
                unverified.add("State information unavailable");
            } else {
                unsatisfied.add("Applicable only in: " + rule.getApplicableState());
            }

            // Ownership check
            if (!"ANY".equalsIgnoreCase(rule.getOwnershipRequired())) {
                if (lands.isEmpty()) {
                    unverified.add("Land ownership status not recorded");
                } else {
                    boolean hasOwnership = lands.stream()
                            .anyMatch(l -> rule.getOwnershipRequired().equalsIgnoreCase(l.getOwnershipStatus()));
                    if (hasOwnership) {
                        satisfied.add("Land ownership (" + rule.getOwnershipRequired() + ") matched");
                    } else {
                        unsatisfied.add("Requires " + rule.getOwnershipRequired() + " land ownership");
                    }
                }
            }

            // Max landholding check
            if (rule.getMaxLandholdingAcres() != null) {
                if (lands.isEmpty() && (profile == null || profile.getTotalLandholdingAcres() == null)) {
                    unverified.add("Total landholding area not recorded");
                } else {
                    BigDecimal effectiveAcres = totalLandAcres.compareTo(BigDecimal.ZERO) > 0
                            ? totalLandAcres
                            : profile.getTotalLandholdingAcres();
                    if (effectiveAcres.compareTo(rule.getMaxLandholdingAcres()) <= 0) {
                        satisfied.add("Landholding (" + effectiveAcres + " acres) within limit (" + rule.getMaxLandholdingAcres() + " acres)");
                    } else {
                        unsatisfied.add("Landholding (" + effectiveAcres + " acres) exceeds limit (" + rule.getMaxLandholdingAcres() + " acres)");
                    }
                }
            }

            // Max annual income check
            if (rule.getMaxAnnualIncome() != null) {
                if (profile == null || profile.getAnnualIncome() == null) {
                    unverified.add("Annual income not recorded in profile");
                } else if (profile.getAnnualIncome().compareTo(rule.getMaxAnnualIncome()) <= 0) {
                    satisfied.add("Annual income within limit");
                } else {
                    unsatisfied.add("Annual income exceeds scheme limit");
                }
            }

            // Farmer category check
            if (rule.getFarmerCategory() != null && !rule.getFarmerCategory().isBlank()) {
                if (profile == null || profile.getFarmingCategory() == null || profile.getFarmingCategory().isBlank()) {
                    unverified.add("Farmer category not recorded in profile");
                } else if (rule.getFarmerCategory().equalsIgnoreCase(profile.getFarmingCategory())) {
                    satisfied.add("Farmer category (" + profile.getFarmingCategory() + ") matched");
                } else {
                    unsatisfied.add("Applicable for " + rule.getFarmerCategory() + " category");
                }
            }
        }

        String status;
        if (!unsatisfied.isEmpty()) {
            status = "CRITERIA_NOT_MATCHED";
        } else if (satisfied.isEmpty() && !unverified.isEmpty()) {
            status = "INFORMATION_UNAVAILABLE";
        } else if (!unverified.isEmpty()) {
            status = "POSSIBLY_ELIGIBLE_MORE_INFO";
        } else {
            status = "POTENTIALLY_ELIGIBLE";
        }

        SchemeMatch match = new SchemeMatch();
        match.setUser(user);
        match.setScheme(scheme);
        match.setEligibilityStatus(status);
        match.setSatisfiedConditions(String.join("; ", satisfied));
        match.setUnverifiedConditions(String.join("; ", unverified));
        match.setUnsatisfiedConditions(String.join("; ", unsatisfied));
        return match;
    }

    private SchemeMatchDto toDto(SchemeMatch m) {
        SchemeMatchDto dto = new SchemeMatchDto();
        GovernmentScheme s = m.getScheme();
        dto.setId(m.getId());
        dto.setSchemeId(s.getId());
        dto.setSchemeName(s.getSchemeName());
        dto.setAuthority(s.getAuthority());
        dto.setCategory(s.getCategory());
        dto.setEligibilityStatus(m.getEligibilityStatus());
        dto.setSatisfiedConditions(m.getSatisfiedConditions());
        dto.setUnverifiedConditions(m.getUnverifiedConditions());
        dto.setUnsatisfiedConditions(m.getUnsatisfiedConditions());
        dto.setRequiredDocuments(s.getRequiredDocuments());
        dto.setBenefits(s.getBenefits());
        dto.setOfficialUrl(s.getOfficialUrl());
        dto.setOfficialSource(s.getOfficialSource());
        dto.setVerificationDate(s.getVerificationDate());
        return dto;
    }
}
