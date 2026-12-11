package com.mining.koscheithedeathless.design.devworkingpurpose.repository;

import com.mining.koscheithedeathless.design.devworkingpurpose.model.WorkingPurpose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkingPurposeRepository extends JpaRepository<WorkingPurpose, Long> {
}
