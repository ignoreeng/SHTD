package com.herdmanager.domain.model;

import com.herdmanager.domain.model.ReproductiveStatus;
import jakarta.persistence.*;
import lombok.*;

/**
 * Шаг протокола воспроизводства
 */
@Entity
@Table(name = "protocol_steps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProtocolStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Протокол, к которому принадлежит шаг
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "protocol_id", nullable = false)
    private Protocol protocol;

    /**
     * Номер шага в протоколе
     */
    @Column(name = "step_number", nullable = false)
    private Integer stepNumber;

    /**
     * Название шага
     */
    @Column(nullable = false)
    private String name;

    /**
     * Описание шага
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Условие запуска (JSON)
     * Например: день после отела, статус животного и т.д.
     */
    @Column(name = "trigger_condition", columnDefinition = "JSONB")
    private String triggerCondition;

    /**
     * Срок выполнения (дни от начала протокола или от предыдущего шага)
     */
    @Column(name = "due_days")
    private Integer dueDays;

    /**
     * Тип задачи (осеменение, инъекция, проверка и т.д.)
     */
    @Column(name = "task_type")
    private String taskType;

    /**
     * Описание задачи
     */
    @Column(name = "task_description", columnDefinition = "TEXT")
    private String taskDescription;

    /**
     * Препарат (если требуется)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_id")
    private Drug drug;

    /**
     * Дозировка препарата
     */
    @Column(name = "drug_dosage")
    private String drugDosage;

    /**
     * Переход статуса после выполнения шага
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "status_transition")
    private ReproductiveStatus statusTransition;

    /**
     * Активен ли шаг
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
