package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.MineSupportType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineSupportTypeRepository extends JpaRepository<MineSupportType, Long> {
    List<MineSupportType> findByMineSupportScheme_MineSupportSchemeId(Long schemeId);
}