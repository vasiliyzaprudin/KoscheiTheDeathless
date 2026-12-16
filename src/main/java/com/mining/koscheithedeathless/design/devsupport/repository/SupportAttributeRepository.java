package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.SupportAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupportAttributeRepository extends JpaRepository<SupportAttribute, Long> {
}