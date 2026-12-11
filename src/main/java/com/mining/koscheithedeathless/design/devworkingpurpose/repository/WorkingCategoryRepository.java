package com.mining.koscheithedeathless.design.devworkingpurpose.repository;

import com.mining.koscheithedeathless.design.devworkingpurpose.model.WorkingCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkingCategoryRepository extends JpaRepository<WorkingCategory, Long> {
}
