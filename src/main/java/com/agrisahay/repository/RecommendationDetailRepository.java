package com.agrisahay.repository;

import com.agrisahay.entity.RecommendationDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RecommendationDetailRepository extends JpaRepository<RecommendationDetail, Long> {
    @Query("SELECT d.crop.cropName, COUNT(d) FROM RecommendationDetail d GROUP BY d.crop.cropName ORDER BY COUNT(d) DESC")
    List<Object[]> countPopularRecommendedCrops();
}
