package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.MineSupportVariety;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineSupportVarietyRepository extends JpaRepository<MineSupportVariety, Long> {
    List<MineSupportVariety> findByMineSupportType_MineSupportTypeId(Long typeId);
}