package com.agrisahay.repository;

import com.agrisahay.entity.CropDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CropDetailRepository extends JpaRepository<CropDetail, Long> {
    List<CropDetail> findByActiveTrueOrderByCropNameAsc();
    boolean existsByCropNameIgnoreCase(String cropName);
    long countByActiveTrue();
}
