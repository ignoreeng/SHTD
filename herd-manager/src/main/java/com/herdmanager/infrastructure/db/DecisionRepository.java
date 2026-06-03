package com.herdmanager.infrastructure.db;

import com.herdmanager.domain.decision.HerdDecision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DecisionRepository extends JpaRepository<HerdDecision, Long> {
    List<HerdDecision> findByAnimalId(Long animalId);
    List<HerdDecision> findByStatus(String status);
    List<HerdDecision> findByBatchId(String batchId);
}
