package com.mining.koscheithedeathless.design.devclassification.repository;

import com.mining.koscheithedeathless.design.devclassification.model.StabilityPropertyValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RangeValuePropertyStabilityNameRepository
        extends JpaRepository<StabilityPropertyValue, Long> {

    List<StabilityPropertyValue> findByPropertyStability_PropertyStabilityId(Long propertyId);
}