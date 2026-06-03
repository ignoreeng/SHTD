package com.herdmanager.infrastructure.db;

import com.herdmanager.domain.animal.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    Optional<Animal> findByEarTag(String earTag);
    Optional<Animal> findByRfid(String rfid);
}
