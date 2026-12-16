package com.mining.koscheithedeathless.design.devsupport.repository;

import com.mining.koscheithedeathless.design.devsupport.model.MineSupportLag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MineSupportLagRepository extends JpaRepository<MineSupportLag, Long> {
    Optional<MineSupportLag> findByMineSupportType_MineSupportTypeId(Long typeId);
    void deleteByMineSupportType_MineSupportTypeId(Long typeId);
}