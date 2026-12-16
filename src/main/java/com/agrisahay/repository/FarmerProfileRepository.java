package com.agrisahay.repository;

import com.agrisahay.entity.FarmerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface FarmerProfileRepository extends JpaRepository<FarmerProfile, Long> {
    Optional<FarmerProfile> findByUserId(Long userId);

    @Query("SELECT f.state, COUNT(f) FROM FarmerProfile f GROUP BY f.state")
    List<Object[]> countFarmersByState();
}
