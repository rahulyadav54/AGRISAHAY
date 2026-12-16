package com.agrisahay.service;

import com.agrisahay.dto.FarmerProfileDto;

public interface FarmerProfileService {
    FarmerProfileDto getMyProfile();
    FarmerProfileDto updateMyProfile(FarmerProfileDto dto);
}
