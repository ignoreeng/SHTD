package com.herdmanager.infrastructure.db;

import com.herdmanager.domain.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByAnimalId(Long animalId);
    List<Event> findByBatchId(String batchId);
}
