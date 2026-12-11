package com.mining.koscheithedeathless.design.devclassification.repository;

import com.mining.koscheithedeathless.design.devclassification.model.MinePropertyStabilityValues;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MinePropertyStabilityValuesRepository extends JpaRepository<MinePropertyStabilityValues, Long> {

    // 1. Поиск по классу (mineGeologicalStabilityClassId -> mineGeologicalStabilityClassId)
    List<MinePropertyStabilityValues> findByMineGeologicalStabilityClassId_MineGeologicalStabilityClassId(Long classMineId);

    // 2. Поиск по классу и свойству (propertyStabilityId -> stabilityPropertyId)
    Optional<MinePropertyStabilityValues> findByMineGeologicalStabilityClassId_MineGeologicalStabilityClassIdAndPropertyStabilityId_StabilityPropertyId(
            Long classMineId, Long propertyId);
}