package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.SupportVarietyParameter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupportVarietyParameterRepository
        extends JpaRepository<SupportVarietyParameter, Long> {
    List<SupportVarietyParameter> findBySupportVariety_SupportVarietyId(Long varietyId);
}