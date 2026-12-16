package com.agrisahay.service.impl;

import com.agrisahay.dto.LandDto;
import com.agrisahay.dto.SoilDto;
import com.agrisahay.entity.LandDetail;
import com.agrisahay.entity.SoilDetail;
import com.agrisahay.entity.User;
import com.agrisahay.exception.ResourceNotFoundException;
import com.agrisahay.exception.UnauthorizedException;
import com.agrisahay.repository.LandDetailRepository;
import com.agrisahay.repository.SoilDetailRepository;
import com.agrisahay.security.SecurityUtils;
import com.agrisahay.service.ActivityLogService;
import com.agrisahay.service.FileStorageService;
import com.agrisahay.service.LandService;
import com.agrisahay.util.AreaConverter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class LandServiceImpl implements LandService {

    private final LandDetailRepository landRepository;
    private final SoilDetailRepository soilRepository;
    private final SecurityUtils securityUtils;
    private final FileStorageService fileStorageService;
    private final ActivityLogService activityLogService;

    public LandServiceImpl(LandDetailRepository landRepository,
                           SoilDetailRepository soilRepository,
                           SecurityUtils securityUtils,
                           FileStorageService fileStorageService,
                           ActivityLogService activityLogService) {
        this.landRepository = landRepository;
        this.soilRepository = soilRepository;
        this.securityUtils = securityUtils;
        this.fileStorageService = fileStorageService;
        this.activityLogService = activityLogService;
    }

    @Override
    @Transactional
    public LandDto createLand(LandDto dto) {
        User user = securityUtils.getCurrentUser();
        LandDetail land = new LandDetail();
        land.setUser(user);
        mapDtoToEntity(dto, land);
        land = landRepository.save(land);
        activityLogService.log(user.getId(), "LAND_ADDED", "Added land record: " + land.getLandName());
        return toLandDto(land);
    }

    @Override
    public List<LandDto> getMyLands() {
        User user = securityUtils.getCurrentUser();
        return landRepository.findByUserIdAndActiveTrueOrderByCreatedAtDesc(user.getId())
                .stream().map(this::toLandDto).toList();
    }

    @Override
    public LandDto getLandById(Long id) {
        return toLandDto(getOwnedLand(id));
    }

    @Override
    @Transactional
    public LandDto updateLand(Long id, LandDto dto) {
        LandDetail land = getOwnedLand(id);
        mapDtoToEntity(dto, land);
        land = landRepository.save(land);
        activityLogService.log(land.getUser().getId(), "LAND_UPDATED", "Updated land record: " + land.getLandName());
        return toLandDto(land);
    }

    @Override
    @Transactional
    public void deleteLand(Long id) {
        LandDetail land = getOwnedLand(id);
        land.setActive(false);
        landRepository.save(land);
        activityLogService.log(land.getUser().getId(), "LAND_DELETED", "Removed land record: " + land.getLandName());
    }

    @Override
    @Transactional
    public LandDto uploadLandDocument(Long landId, MultipartFile file) {
        LandDetail land = getOwnedLand(landId);
        String path = fileStorageService.storeFile(file, land.getUser().getId(), "land-docs");
        land.setDocumentPath(path);
        return toLandDto(landRepository.save(land));
    }

    @Override
    @Transactional
    public SoilDto addSoilRecord(Long landId, SoilDto dto) {
        LandDetail land = getOwnedLand(landId);
        SoilDetail soil = new SoilDetail();
        soil.setLand(land);
        mapSoilDtoToEntity(dto, soil);
        soil = soilRepository.save(soil);
        activityLogService.log(land.getUser().getId(), "SOIL_ADDED", "Added soil record for " + land.getLandName());
        return toSoilDto(soil);
    }

    @Override
    public List<SoilDto> getSoilRecords(Long landId) {
        getOwnedLand(landId);
        return soilRepository.findByLandIdOrderByCreatedAtDesc(landId)
                .stream().map(this::toSoilDto).toList();
    }

    @Override
    @Transactional
    public SoilDto updateSoilRecord(Long soilId, SoilDto dto) {
        User user = securityUtils.getCurrentUser();
        SoilDetail soil = soilRepository.findById(soilId)
                .orElseThrow(() -> new ResourceNotFoundException("Soil record not found"));
        if (!soil.getLand().getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You do not have permission to access this soil record");
        }
        mapSoilDtoToEntity(dto, soil);
        soil = soilRepository.save(soil);
        return toSoilDto(soil);
    }

    @Override
    @Transactional
    public SoilDto uploadSoilDocument(Long soilId, MultipartFile file) {
        User user = securityUtils.getCurrentUser();
        SoilDetail soil = soilRepository.findById(soilId)
                .orElseThrow(() -> new ResourceNotFoundException("Soil record not found"));
        if (!soil.getLand().getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You do not have permission to access this soil record");
        }
        String path = fileStorageService.storeFile(file, user.getId(), "soil-reports");
        soil.setReportDocumentPath(path);
        return toSoilDto(soilRepository.save(soil));
    }

    private LandDetail getOwnedLand(Long landId) {
        User user = securityUtils.getCurrentUser();
        LandDetail land = landRepository.findById(landId)
                .filter(LandDetail::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Land record not found"));
        if (!land.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("You do not have permission to access this land record");
        }
        return land;
    }

    private void mapDtoToEntity(LandDto dto, LandDetail land) {
        land.setLandName(dto.getLandName().trim());
        land.setState(dto.getState().trim());
        land.setDistrict(dto.getDistrict().trim());
        land.setVillage(dto.getVillage().trim());
        land.setSurveyNumber(dto.getSurveyNumber());
        land.setTotalArea(dto.getTotalArea());
        land.setMeasurementUnit(dto.getMeasurementUnit().trim().toUpperCase());
        land.setAreaInAcres(AreaConverter.toAcres(dto.getTotalArea(), dto.getMeasurementUnit()));
        land.setOwnershipStatus(dto.getOwnershipStatus().trim().toUpperCase());
        land.setIrrigationAvailable(dto.isIrrigationAvailable());
        land.setWaterSource(dto.getWaterSource());
        land.setIrrigationType(dto.getIrrigationType());
        if (dto.getCultivationStatus() != null) {
            land.setCultivationStatus(dto.getCultivationStatus().trim());
        }
    }

    private void mapSoilDtoToEntity(SoilDto dto, SoilDetail soil) {
        soil.setSoilType(dto.getSoilType().trim());
        soil.setSoilPh(dto.getSoilPh());
        soil.setNitrogen(dto.getNitrogen());
        soil.setPhosphorus(dto.getPhosphorus());
        soil.setPotassium(dto.getPotassium());
        soil.setOrganicCarbon(dto.getOrganicCarbon());
        soil.setSoilTestDate(dto.getSoilTestDate());
        soil.setSoilTestingStatus(dto.getSoilTestingStatus() != null ? dto.getSoilTestingStatus().trim().toUpperCase() : "UNKNOWN");
        soil.setObservations(dto.getObservations());
    }

    private LandDto toLandDto(LandDetail l) {
        LandDto dto = new LandDto();
        dto.setId(l.getId());
        dto.setLandName(l.getLandName());
        dto.setState(l.getState());
        dto.setDistrict(l.getDistrict());
        dto.setVillage(l.getVillage());
        dto.setSurveyNumber(l.getSurveyNumber());
        dto.setTotalArea(l.getTotalArea());
        dto.setMeasurementUnit(l.getMeasurementUnit());
        dto.setAreaInAcres(l.getAreaInAcres());
        dto.setOwnershipStatus(l.getOwnershipStatus());
        dto.setIrrigationAvailable(l.isIrrigationAvailable());
        dto.setWaterSource(l.getWaterSource());
        dto.setIrrigationType(l.getIrrigationType());
        dto.setCultivationStatus(l.getCultivationStatus());
        dto.setDocumentPath(l.getDocumentPath());
        return dto;
    }

    private SoilDto toSoilDto(SoilDetail s) {
        SoilDto dto = new SoilDto();
        dto.setId(s.getId());
        dto.setLandId(s.getLand().getId());
        dto.setSoilType(s.getSoilType());
        dto.setSoilPh(s.getSoilPh());
        dto.setNitrogen(s.getNitrogen());
        dto.setPhosphorus(s.getPhosphorus());
        dto.setPotassium(s.getPotassium());
        dto.setOrganicCarbon(s.getOrganicCarbon());
        dto.setSoilTestDate(s.getSoilTestDate());
        dto.setSoilTestingStatus(s.getSoilTestingStatus());
        dto.setObservations(s.getObservations());
        dto.setReportDocumentPath(s.getReportDocumentPath());
        return dto;
    }
}
