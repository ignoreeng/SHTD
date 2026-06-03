package com.herdmanager.infrastructure.db;

import com.herdmanager.domain.alert.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByAnimalId(Long animalId);
    List<Alert> findByStatus(String status);
    List<Alert> findByBatchId(String batchId);
}
