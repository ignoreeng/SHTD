package com.herdmanager.repository.task;

import com.herdmanager.domain.model.Task;
import com.herdmanager.domain.model.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Репозиторий для задач
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Поиск по номеру задачи
     */
    Task findByTaskNumber(String taskNumber);

    /**
     * Задачи для конкретного животного
     */
    Page<Task> findByAnimalIdOrderByDueDateAsc(Long animalId, Pageable pageable);

    /**
     * Все задачи для животного
     */
    List<Task> findByAnimalIdOrderByDueDateAsc(Long animalId);

    /**
     * Задачи для группы животных
     */
    Page<Task> findByGroupIdOrderByDueDateAsc(Long groupId, Pageable pageable);

    /**
     * Задачи для исполнителя
     */
    Page<Task> findByAssignedToIdOrderByDueDateAsc(Long userId, Pageable pageable);

    /**
     * Задачи для исполнителя по статусу
     */
    Page<Task> findByAssignedToIdAndStatusOrderByDueDateAsc(Long userId, TaskStatus status, Pageable pageable);

    /**
     * Задачи по статусу
     */
    Page<Task> findByStatusOrderByDueDateAsc(TaskStatus status, Pageable pageable);

    /**
     * Просроченные задачи
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate < :date AND t.status = 'PENDING'")
    Page<Task> findOverdueTasks(@Param("date") LocalDate date, Pageable pageable);

    /**
     * Задачи на сегодня
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate = :date AND t.status IN ('PENDING', 'IN_PROGRESS')")
    List<Task> findTasksForDate(@Param("date") LocalDate date);

    /**
     * Задачи за период
     */
    Page<Task> findByDueDateBetween(LocalDate startDate, LocalDate endDate, Pageable pageable);

    /**
     * Задачи по протоколу
     */
    List<Task> findByProtocolId(Long protocolId);

    /**
     * Активные задачи (не выполненные)
     */
    @Query("SELECT t FROM Task t WHERE t.status IN ('PENDING', 'IN_PROGRESS') ORDER BY t.priority, t.dueDate")
    Page<Task> findActiveTasks(Pageable pageable);

    /**
     * Подсчет задач по статусу
     */
    long countByStatus(TaskStatus status);

    /**
     * Подсчет задач для исполнителя
     */
    long countByAssignedToIdAndStatus(Long userId, TaskStatus status);

    /**
     * Несинхронизированные задачи
     */
    List<Task> findBySyncedFalse();
}
