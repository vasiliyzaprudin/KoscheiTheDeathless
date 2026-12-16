package com.mining.koscheithedeathless.design.devworkingpurpose.repository;

import com.mining.koscheithedeathless.design.devworkingpurpose.model.MineWorkingPurposeScheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineWorkingPurposeSchemeRepository
        extends JpaRepository<MineWorkingPurposeScheme, Long> {

    List<MineWorkingPurposeScheme> findByOrganization_OrganizationId(Long organizationId);
}