package com.agrisahay.service;

import com.agrisahay.dto.CropRecommendationRequest;
import com.agrisahay.dto.CropRecommendationResponse;
import com.agrisahay.entity.CropDetail;

import java.util.List;

public interface CropRecommendationService {
    List<CropDetail> getAllActiveCrops();
    CropDetail getCropById(Long id);
    CropRecommendationResponse generateRecommendation(CropRecommendationRequest request);
    List<CropRecommendationResponse> getRecommendationHistory();
    CropRecommendationResponse getRecommendationById(Long id);
}
