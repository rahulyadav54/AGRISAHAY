package com.agrisahay.repository;

import com.agrisahay.entity.FarmCalculation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmCalculationRepository extends JpaRepository<FarmCalculation, Long> {
    List<FarmCalculation> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserId(Long userId);
}
