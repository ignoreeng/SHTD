package com.herdmanager.repository.event;

import com.herdmanager.domain.enums.EventType;
import com.herdmanager.domain.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Репозиторий для событий
 */
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    /**
     * События для конкретного животного
     */
    Page<Event> findByAnimalIdOrderByEventDateTimeDesc(Long animalId, Pageable pageable);

    /**
     * Все события для животного (без пагинации)
     */
    List<Event> findByAnimalIdOrderByEventDateTimeDesc(Long animalId);

    /**
     * События по типу
     */
    Page<Event> findByEventTypeOrderByEventDateTimeDesc(EventType eventType, Pageable pageable);

    /**
     * События по типу для животного
     */
    List<Event> findByAnimalIdAndEventTypeOrderByEventDateTimeDesc(Long animalId, EventType eventType);

    /**
     * События за период
     */
    Page<Event> findByEventDateTimeBetween(LocalDateTime startDateTime, LocalDateTime endDateTime, Pageable pageable);

    /**
     * События за период для животного
     */
    Page<Event> findByAnimalIdAndEventDateTimeBetween(
            Long animalId, 
            LocalDateTime startDateTime, 
            LocalDateTime endDateTime, 
            Pageable pageable
    );

    /**
     * События по группе
     */
    Page<Event> findByGroupIdOrderByEventDateTimeDesc(Long groupId, Pageable pageable);

    /**
     * События по пользователю
     */
    Page<Event> findByUserIdOrderByEventDateTimeDesc(Long userId, Pageable pageable);

    /**
     * События по источнику данных
     */
    Page<Event> findByDataSourceOrderByEventDateTimeDesc(String dataSource, Pageable pageable);

    /**
     * Несинхронизированные события
     */
    List<Event> findBySyncedFalse();

    /**
     * Подсчет событий по типу за период
     */
    long countByEventTypeAndEventDateTimeBetween(
            EventType eventType, 
            LocalDateTime startDateTime, 
            LocalDateTime endDateTime
    );

    /**
     * Последние события
     */
    @Query("SELECT e FROM Event e WHERE e.eventDateTime >= :dateTime ORDER BY e.eventDateTime DESC")
    Page<Event> findRecentEvents(@Param("dateTime") LocalDateTime dateTime, Pageable pageable);

    /**
     * События с геолокацией
     */
    List<Event> findByLatitudeNotNullAndLongitudeNotNull();
}
