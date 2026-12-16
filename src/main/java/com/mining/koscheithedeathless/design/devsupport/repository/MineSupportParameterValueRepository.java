package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.MineSupportParameterValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineSupportParameterValueRepository
        extends JpaRepository<MineSupportParameterValue, Long> {
    List<MineSupportParameterValue> findByMineSupportVariety_MineSupportVarietyId(Long varietyId);
    void deleteByMineSupportVariety_MineSupportVarietyId(Long varietyId);
}