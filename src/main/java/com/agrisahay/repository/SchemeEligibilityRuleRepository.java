package com.agrisahay.repository;

import com.agrisahay.entity.SchemeEligibilityRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SchemeEligibilityRuleRepository extends JpaRepository<SchemeEligibilityRule, Long> {
    List<SchemeEligibilityRule> findBySchemeIdAndActiveTrue(Long schemeId);
}
