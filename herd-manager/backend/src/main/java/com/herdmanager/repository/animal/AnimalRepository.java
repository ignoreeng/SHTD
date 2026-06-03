package com.herdmanager.repository.animal;

import com.herdmanager.domain.model.ReproductiveStatus;
import com.herdmanager.domain.model.Animal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для работы с животными
 */
@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {

    /**
     * Поиск по внутреннему идентификатору
     */
    Optional<Animal> findByInternalId(String internalId);

    /**
     * Поиск по ушному номеру
     */
    Optional<Animal> findByEarTag(String earTag);

    /**
     * Поиск по RFID
     */
    Optional<Animal> findByRfid(String rfid);

    /**
     * Поиск по номеру хозяйства
     */
    Optional<Animal> findByFarmNumber(String farmNumber);

    /**
     * Поиск по нескольким идентификаторам
     */
    List<Animal> findByInternalIdIn(List<String> internalIds);

    /**
     * Поиск животных по репродуктивному статусу
     */
    Page<Animal> findByReproductiveStatus(ReproductiveStatus status, Pageable pageable);

    /**
     * Поиск активных животных (не выбывших)
     */
    Page<Animal> findByCulledFalse(Pageable pageable);

    /**
     * Поиск животных по группе
     */
    Page<Animal> findByGroupId(Long groupId, Pageable pageable);

    /**
     * Поиск стельных животных
     */
    @Query("SELECT a FROM Animal a WHERE a.reproductiveStatus IN :pregnantStatuses AND a.culled = false")
    Page<Animal> findPregnantAnimals(@Param("pregnantStatuses") List<ReproductiveStatus> pregnantStatuses, Pageable pageable);

    /**
     * Поиск лактирующих животных
     */
    @Query("SELECT a FROM Animal a WHERE a.reproductiveStatus = :lactatingStatus AND a.culled = false")
    Page<Animal> findLactatingAnimals(@Param("lactatingStatus") ReproductiveStatus lactatingStatus, Pageable pageable);

    /**
     * Поиск животных, готовых к осеменению
     */
    @Query("SELECT a FROM Animal a WHERE a.reproductiveStatus IN :readyStatuses AND a.culled = false")
    Page<Animal> findReadyForInsemination(@Param("readyStatuses") List<ReproductiveStatus> readyStatuses, Pageable pageable);

    /**
     * Поиск животных по виду и полу
     */
    List<Animal> findBySpeciesAndFemale(Boolean species, Boolean female);

    /**
     * Поиск животных по дате рождения (диапазон)
     */
    Page<Animal> findByBirthDateBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);

    /**
     * Подсчет животных по статусу
     */
    long countByReproductiveStatusAndCulledFalse(ReproductiveStatus status);

    /**
     * Подсчет всех активных животных
     */
    long countByCulledFalse();

    /**
     * Поиск животных матери
     */
    List<Animal> findByMotherId(Long motherId);
}
