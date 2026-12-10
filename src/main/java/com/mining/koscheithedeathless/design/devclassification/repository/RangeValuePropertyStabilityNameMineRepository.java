package com.mining.koscheithedeathless.design.devclassification.repository;

import com.mining.koscheithedeathless.design.devclassification.model.MinePropertyStabilityValues;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RangeValuePropertyStabilityNameMineRepository
        extends JpaRepository<MinePropertyStabilityValues, Long> {

    List<MinePropertyStabilityValues> findByGeologicalStabilityClassMine_GeologicalStabilityClassMineId(Long classMineId);

    Optional<MinePropertyStabilityValues> findByGeologicalStabilityClassMine_GeologicalStabilityClassMineIdAndPropertyStability_PropertyStabilityId(
            Long classMineId, Long propertyId);
}