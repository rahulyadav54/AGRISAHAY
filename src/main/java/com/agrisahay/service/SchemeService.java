package com.agrisahay.service;

import com.agrisahay.dto.SchemeMatchDto;
import com.agrisahay.entity.GovernmentScheme;

import java.util.List;

public interface SchemeService {
    List<GovernmentScheme> getAllActiveSchemes();
    GovernmentScheme getSchemeById(Long id);
    List<SchemeMatchDto> checkEligibility();
    List<SchemeMatchDto> getMyMatches();
    SchemeMatchDto getMatchById(Long id);
}
