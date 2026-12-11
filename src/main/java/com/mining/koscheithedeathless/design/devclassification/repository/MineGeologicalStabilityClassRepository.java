package com.mining.koscheithedeathless.design.devclassification.repository;

import com.mining.koscheithedeathless.design.devclassification.model.MineGeologicalStabilityClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineGeologicalStabilityClassRepository
        extends JpaRepository<MineGeologicalStabilityClass, Long> {

    List<MineGeologicalStabilityClass> findByOrganizationId_OrganizationId(Long organizationId);
}
