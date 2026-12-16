package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.SupportVarietyAttributeValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupportVarietyAttributeValueRepository
        extends JpaRepository<SupportVarietyAttributeValue, Long> {
    List<SupportVarietyAttributeValue> findBySupportVariety_SupportVarietyId(Long varietyId);
}