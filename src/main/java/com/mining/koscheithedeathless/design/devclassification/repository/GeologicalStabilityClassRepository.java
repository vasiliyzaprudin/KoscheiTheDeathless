package com.mining.koscheithedeathless.design.devclassification.repository;


import com.mining.koscheithedeathless.design.devclassification.model.GeologicalStabilityClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeologicalStabilityClassRepository
        extends JpaRepository<GeologicalStabilityClass, Long> {}