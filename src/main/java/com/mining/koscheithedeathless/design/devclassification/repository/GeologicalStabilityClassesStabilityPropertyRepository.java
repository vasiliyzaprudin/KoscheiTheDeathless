package com.mining.koscheithedeathless.design.devclassification.repository;

import com.mining.koscheithedeathless.design.devclassification.model.GeologicalStabilityClassesStabilityProperty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GeologicalStabilityClassesStabilityPropertyRepository
        extends JpaRepository<GeologicalStabilityClassesStabilityProperty, Long> {
    List<GeologicalStabilityClassesStabilityProperty>
    findByGeologicalStabilityClass_GeologicalStabilityClassId(Long globalClassId);
}