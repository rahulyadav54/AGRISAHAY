package com.agrisahay.repository;

import com.agrisahay.entity.SchemeMatch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SchemeMatchRepository extends JpaRepository<SchemeMatch, Long> {
    List<SchemeMatch> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserIdAndEligibilityStatus(Long userId, String eligibilityStatus);
    void deleteByUserId(Long userId);
}
