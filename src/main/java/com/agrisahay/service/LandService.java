package com.agrisahay.service;

import com.agrisahay.dto.LandDto;
import com.agrisahay.dto.SoilDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface LandService {
    LandDto createLand(LandDto dto);
    List<LandDto> getMyLands();
    LandDto getLandById(Long id);
    LandDto updateLand(Long id, LandDto dto);
    void deleteLand(Long id);
    LandDto uploadLandDocument(Long landId, MultipartFile file);

    SoilDto addSoilRecord(Long landId, SoilDto dto);
    List<SoilDto> getSoilRecords(Long landId);
    SoilDto updateSoilRecord(Long soilId, SoilDto dto);
    SoilDto uploadSoilDocument(Long soilId, MultipartFile file);
}
