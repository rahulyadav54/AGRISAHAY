package com.agrisahay.service.impl;

import com.agrisahay.dto.FarmerProfileDto;
import com.agrisahay.entity.FarmerProfile;
import com.agrisahay.entity.User;
import com.agrisahay.exception.ResourceNotFoundException;
import com.agrisahay.repository.FarmerProfileRepository;
import com.agrisahay.repository.UserRepository;
import com.agrisahay.security.SecurityUtils;
import com.agrisahay.service.ActivityLogService;
import com.agrisahay.service.FarmerProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FarmerProfileServiceImpl implements FarmerProfileService {

    private final FarmerProfileRepository farmerProfileRepository;
    private final UserRepository userRepository;
    private final SecurityUtils securityUtils;
    private final ActivityLogService activityLogService;

    public FarmerProfileServiceImpl(FarmerProfileRepository farmerProfileRepository,
                                    UserRepository userRepository,
                                    SecurityUtils securityUtils,
                                    ActivityLogService activityLogService) {
        this.farmerProfileRepository = farmerProfileRepository;
        this.userRepository = userRepository;
        this.securityUtils = securityUtils;
        this.activityLogService = activityLogService;
    }

    @Override
    public FarmerProfileDto getMyProfile() {
        User user = securityUtils.getCurrentUser();
        FarmerProfile profile = farmerProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Farmer profile not found"));
        return toDto(user, profile);
    }

    @Override
    @Transactional
    public FarmerProfileDto updateMyProfile(FarmerProfileDto dto) {
        User user = securityUtils.getCurrentUser();
        FarmerProfile profile = farmerProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Farmer profile not found"));

        user.setFullName(dto.getFullName().trim());
        user.setMobileNumber(dto.getMobileNumber().trim());
        userRepository.save(user);

        profile.setState(dto.getState().trim());
        profile.setDistrict(dto.getDistrict().trim());
        profile.setVillage(dto.getVillage().trim());
        if (dto.getPreferredLanguage() != null) profile.setPreferredLanguage(dto.getPreferredLanguage().trim());
        profile.setAddress(dto.getAddress());
        profile.setFarmingExperienceYears(dto.getFarmingExperienceYears());
        profile.setTotalLandholdingAcres(dto.getTotalLandholdingAcres());
        profile.setFarmingCategory(dto.getFarmingCategory());
        profile.setPreferredCrops(dto.getPreferredCrops());
        profile.setAnnualIncome(dto.getAnnualIncome());
        profile.setProfileCompletionPercent(calculateCompletion(profile));

        profile = farmerProfileRepository.save(profile);
        activityLogService.log(user.getId(), "PROFILE_UPDATED", "Farmer updated profile details");
        return toDto(user, profile);
    }

    private int calculateCompletion(FarmerProfile p) {
        int score = 50; // base fields from registration
        if (p.getAddress() != null && !p.getAddress().isBlank()) score += 10;
        if (p.getFarmingExperienceYears() != null) score += 10;
        if (p.getTotalLandholdingAcres() != null) score += 10;
        if (p.getFarmingCategory() != null && !p.getFarmingCategory().isBlank()) score += 10;
        if (p.getPreferredCrops() != null && !p.getPreferredCrops().isBlank()) score += 5;
        if (p.getAnnualIncome() != null) score += 5;
        return Math.min(score, 100);
    }

    private FarmerProfileDto toDto(User user, FarmerProfile p) {
        FarmerProfileDto dto = new FarmerProfileDto();
        dto.setUserId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setMobileNumber(user.getMobileNumber());
        dto.setState(p.getState());
        dto.setDistrict(p.getDistrict());
        dto.setVillage(p.getVillage());
        dto.setPreferredLanguage(p.getPreferredLanguage());
        dto.setAddress(p.getAddress());
        dto.setFarmingExperienceYears(p.getFarmingExperienceYears());
        dto.setTotalLandholdingAcres(p.getTotalLandholdingAcres());
        dto.setFarmingCategory(p.getFarmingCategory());
        dto.setPreferredCrops(p.getPreferredCrops());
        dto.setAnnualIncome(p.getAnnualIncome());
        dto.setProfileCompletionPercent(p.getProfileCompletionPercent());
        return dto;
    }
}
