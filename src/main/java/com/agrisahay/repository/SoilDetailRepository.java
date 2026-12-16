package com.agrisahay.repository;

import com.agrisahay.entity.SoilDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SoilDetailRepository extends JpaRepository<SoilDetail, Long> {
    List<SoilDetail> findByLandIdOrderByCreatedAtDesc(Long landId);
    Optional<SoilDetail> findTopByLandIdOrderByCreatedAtDesc(Long landId);
}
