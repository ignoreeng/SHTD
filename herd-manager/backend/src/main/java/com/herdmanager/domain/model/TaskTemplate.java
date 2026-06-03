package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

/**
 * Шаблон задачи.
 * 
 * Используется Task Template Engine для автоматического создания задач
 * при изменении репродуктивного статуса животного.
 * 
 * Пример:
 * Статус: POST_CALVING
 * День: 3
 * Создать задачу: "Проверить кетоз"
 */
@Entity
@Table(name = "task_templates", indexes = {
    @Index(name = "idx_template_status", columnList = "trigger_status_id"),
    @Index(name = "idx_template_active", columnList = "is_active")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название шаблона
     */
    @Column(nullable = false, length = 200)
    private String name;

    /**
     * Описание задачи
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Статус, при котором создается задача
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "trigger_status_id", nullable = false)
    private ReproductiveStatus triggerStatus;

    /**
     * День относительно входа в статус (0 = день входа, 3 = через 3 дня)
     */
    @Column(name = "day_offset", nullable = false)
    @Builder.Default
    private Integer dayOffset = 0;

    /**
     * Приоритет задачи (1 - высокий, 5 - низкий)
     */
    @Column(nullable = false)
    @Builder.Default
    private Integer priority = 3;

    /**
     * Категория задачи
     * (VETERINARY, BREEDING, FEEDING, MILKING, MOVEMENT, CHECKUP)
     */
    @Column(length = 50)
    private String category;

    /**
     * Роль исполнителя по умолчанию
     * (VETERINARIAN, INSEMINATOR, OPERATOR, MANAGER)
     */
    @Column(name = "default_role", length = 50)
    private String defaultRole;

    /**
     * Ожидаемая длительность выполнения (в минутах)
     */
    @Column(name = "estimated_duration_min")
    private Integer estimatedDurationMin;

    /**
     * Обязательное выполнение (true) или рекомендация (false)
     */
    @Column(name = "is_mandatory", nullable = false)
    @Builder.Default
    private Boolean isMandatory = true;

    /**
     * Активность шаблона
     */
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    /**
     * Дополнительные параметры (JSON)
     * Например: необходимые препараты, оборудование, чек-лист
     */
    @Column(columnDefinition = "JSONB")
    private String parameters;

    /**
     * Расчет даты выполнения задачи на основе даты входа животного в статус
     */
    public LocalDate calculateDueDate(LocalDate statusEntryDate) {
        if (statusEntryDate == null) {
            return null;
        }
        return statusEntryDate.plusDays(dayOffset);
    }
}
