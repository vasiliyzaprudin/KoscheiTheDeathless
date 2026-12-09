package com.mining.koscheithedeathless.design.devclassification.repository;

import com.mining.koscheithedeathless.design.devclassification.RangeValuePropertyStability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RangeValuePropertyStabilityNameRepository
        extends JpaRepository<RangeValuePropertyStability, Long> {

    List<RangeValuePropertyStability> findByPropertyStability_PropertyStabilityId(Long propertyId);
}