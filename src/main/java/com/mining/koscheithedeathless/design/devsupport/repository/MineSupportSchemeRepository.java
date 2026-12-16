package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.MineSupportScheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineSupportSchemeRepository extends JpaRepository<MineSupportScheme, Long> {

    List<MineSupportScheme> findByMineWorkingPurposeScheme_Organization_OrganizationId(
            Long organizationId);

    boolean existsByMineWorkingPurposeScheme_MineWorkingPurposeSchemeId(Long mineWorkingPurposeSchemeId);

    boolean existsByMineGeologicalStabilityClass_MineGeologicalStabilityClassId(Long mineGeologicalStabilityClassId);
}