package com.mining.koscheithedeathless.mine.repository;

import com.mining.koscheithedeathless.mine.model.Mine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MineRepository extends JpaRepository<Mine, Long> {
}
