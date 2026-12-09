package com.mining.koscheithedeathless.organizationtype.repository;

import com.mining.koscheithedeathless.organizationtype.model.OrganizationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrganizationTypeRepository extends JpaRepository<OrganizationType, Long> {
}
