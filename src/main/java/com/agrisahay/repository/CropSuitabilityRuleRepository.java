package com.agrisahay.repository;

import com.agrisahay.entity.CropSuitabilityRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CropSuitabilityRuleRepository extends JpaRepository<CropSuitabilityRule, Long> {
    Optional<CropSuitabilityRule> findByCropIdAndActiveTrue(Long cropId);
}
