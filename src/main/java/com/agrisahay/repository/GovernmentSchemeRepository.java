package com.agrisahay.repository;

import com.agrisahay.entity.GovernmentScheme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GovernmentSchemeRepository extends JpaRepository<GovernmentScheme, Long> {
    List<GovernmentScheme> findByActiveTrueOrderBySchemeNameAsc();
    long countByActiveTrue();
}
