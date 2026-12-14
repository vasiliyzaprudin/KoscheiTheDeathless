package com.mining.koscheithedeathless.design.devworkingpurpose.repository;

import com.mining.koscheithedeathless.design.devworkingpurpose.model.MineWorkingPurposeScheme;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MineWorkingPurposeSchemeRepository extends JpaRepository<MineWorkingPurposeScheme, Long> {

    @EntityGraph(attributePaths = {
            "purposes",
            "purposes.workingCategory",
            "purposes.workingPurpose"
    })
    List<MineWorkingPurposeScheme> findByOrganizationOrganizationId(Long organizationId);
}