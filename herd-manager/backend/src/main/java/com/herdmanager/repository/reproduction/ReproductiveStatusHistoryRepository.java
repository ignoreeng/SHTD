package com.herdmanager.repository.reproduction;

import com.herdmanager.domain.model.ReproductiveStatus;
import com.herdmanager.domain.model.Animal;
import com.herdmanager.domain.model.ReproductiveStatusHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Репозиторий для истории репродуктивных статусов
 */
@Repository
public interface ReproductiveStatusHistoryRepository extends JpaRepository<ReproductiveStatusHistory, Long> {

    /**
     * История статусов для конкретного животного
     */
    Page<ReproductiveStatusHistory> findByAnimalIdOrderByEventDateDesc(Long animalId, Pageable pageable);

    /**
     * Полная история статусов для животного (без пагинации)
     */
    List<ReproductiveStatusHistory> findByAnimalIdOrderByEventDateDesc(Long animalId);

    /**
     * Поиск по животному и новому статусу
     */
    List<ReproductiveStatusHistory> findByAnimalIdAndNewStatus(Long animalId, ReproductiveStatus newStatus);

    /**
     * Поиск переходов между статусами
     */
    List<ReproductiveStatusHistory> findByAnimalIdAndPreviousStatusAndNewStatus(
            Long animalId, 
            ReproductiveStatus previousStatus, 
            ReproductiveStatus newStatus
    );

    /**
     * История за период
     */
    Page<ReproductiveStatusHistory> findByEventDateBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);

    /**
     * История за период для конкретного животного
     */
    Page<ReproductiveStatusHistory> findByAnimalIdAndEventDateBetween(
            Long animalId, 
            LocalDate startDate, 
            LocalDate endDate, 
            Pageable pageable
    );

    /**
     * Подсчет переходов в статус
     */
    long countByNewStatusAndEventDateBetween(ReproductiveStatus status, LocalDate startDate, LocalDate endDate);

    /**
     * Последние изменения статусов
     */
    @Query("SELECT h FROM ReproductiveStatusHistory h WHERE h.eventDate >= :date ORDER BY h.eventDate DESC")
    Page<ReproductiveStatusHistory> findRecentChanges(@Param("date") LocalDate date, Pageable pageable);

    /**
     * Поиск по ответственному пользователю
     */
    Page<ReproductiveStatusHistory> findByResponsibleUserId(Long userId, Pageable pageable);

    /**
     * Поиск по источнику данных
     */
    Page<ReproductiveStatusHistory> findByDataSource(String dataSource, Pageable pageable);
}
