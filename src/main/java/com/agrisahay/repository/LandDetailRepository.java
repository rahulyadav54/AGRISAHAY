package com.agrisahay.repository;

import com.agrisahay.entity.LandDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface LandDetailRepository extends JpaRepository<LandDetail, Long> {
    List<LandDetail> findByUserIdAndActiveTrueOrderByCreatedAtDesc(Long userId);
    long countByUserIdAndActiveTrue(Long userId);
    long countByActiveTrue();

    @Query("SELECT COALESCE(SUM(l.areaInAcres), 0) FROM LandDetail l WHERE l.user.id = :userId AND l.active = true")
    BigDecimal sumAreaInAcresByUserId(Long userId);

    @Query("SELECT l.district, COUNT(l) FROM LandDetail l WHERE l.active = true GROUP BY l.district")
    List<Object[]> countLandsByDistrict();
}
