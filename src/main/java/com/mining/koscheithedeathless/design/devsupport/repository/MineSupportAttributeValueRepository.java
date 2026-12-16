package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.MineSupportAttributeValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MineSupportAttributeValueRepository
        extends JpaRepository<MineSupportAttributeValue, Long> {
    List<MineSupportAttributeValue> findByMineSupportVariety_MineSupportVarietyId(Long varietyId);
    void deleteByMineSupportVariety_MineSupportVarietyId(Long varietyId);
}