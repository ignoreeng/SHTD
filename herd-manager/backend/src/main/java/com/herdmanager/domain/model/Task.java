package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Задача для сотрудника.
 * Генерируется на основе протоколов, статусов животных и регламентов.
 * 
 * Основной инструмент работы сотрудников в системе Herd Manager.
 * Все задачи привязаны к репродуктивному статусу животного.
 */
@Entity
@Table(name = "tasks", indexes = {
    @Index(name = "idx_task_animal", columnList = "animal_id"),
    @Index(name = "idx_task_assigned", columnList = "assigned_to"),
    @Index(name = "idx_task_status", columnList = "status"),
    @Index(name = "idx_task_due_date", columnList = "due_date"),
    @Index(name = "idx_task_priority", columnList = "priority")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Номер задачи (уникальный)
     */
    @Column(unique = true, nullable = false)
    private String taskNumber;

    /**
     * Название задачи
     */
    @Column(nullable = false)
    private String title;

    /**
     * Описание задачи
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Приоритет задачи (1 - высокий, 5 - низкий)
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer priority = 3;

    /**
     * Статус задачи
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private TaskStatus status = TaskStatus.PENDING;

    /**
     * Животное (если задача связана с конкретным животным)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id")
    private Animal animal;

    /**
     * Группа животных (если задача для группы)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private AnimalGroup group;

    /**
     * Ответственный сотрудник
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to", nullable = false)
    private User assignedTo;

    /**
     * Пользователь, создавший задачу
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    /**
     * Срок выполнения
     */
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    /**
     * Дата создания задачи
     */
    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * Дата выполнения
     */
    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    /**
     * Пользователь, выполнивший задачу
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "completed_by")
    private User completedBy;

    /**
     * Комментарий к выполнению
     */
    @Column(columnDefinition = "TEXT")
    private String completionComment;

    /**
     * Протокол, породивший задачу
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "protocol_id")
    private Protocol protocol;

    /**
     * Шаг протокола
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "protocol_step_id")
    private ProtocolStep protocolStep;

    /**
     * Шаблон задачи, на основе которого создана задача
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    private TaskTemplate template;

    /**
     * Источник задачи (протокол, статус, вручную и т.д.)
     * (PROTOCOL, STATUS_TRIGGER, MANUAL, VETERINARY, BREEDING)
     */
    @Column(name = "source_type")
    private String sourceType;

    /**
     * Синхронизировано с облаком
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean synced = false;

    /**
     * Проверка, просрочена ли задача
     */
    public boolean isOverdue() {
        return status == TaskStatus.PENDING && dueDate.isBefore(LocalDate.now());
    }

    /**
     * Выполнение задачи
     */
    public void complete(User user, String comment) {
        this.status = TaskStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
        this.completedBy = user;
        this.completionComment = comment;
    }
}
