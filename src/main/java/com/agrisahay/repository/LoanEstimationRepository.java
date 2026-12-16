package com.agrisahay.repository;

import com.agrisahay.entity.LoanEstimation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanEstimationRepository extends JpaRepository<LoanEstimation, Long> {
    List<LoanEstimation> findByUserIdOrderByCreatedAtDesc(Long userId);
    long countByUserId(Long userId);
}
