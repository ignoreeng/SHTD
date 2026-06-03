package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * История изменений репродуктивного статуса животного.
 * 
 * Каждое изменение статуса фиксируется как отдельная запись.
 * История никогда не удаляется - это основа для аналитики и AI.
 * 
 * Ключевая сущность для:
 * - отслеживания жизненного цикла животного
 * - расчета Days In Status
 * - анализа репродуктивной воронки
 * - обучения AI моделей
 */
@Entity
@Table(name = "reproductive_status_history", indexes = {
    @Index(name = "idx_history_animal", columnList = "animal_id"),
    @Index(name = "idx_history_event_date", columnList = "event_date"),
    @Index(name = "idx_history_new_status", columnList = "new_status_id"),
    @Index(name = "idx_history_previous_status", columnList = "previous_status_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReproductiveStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Животное
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /**
     * Предыдущий статус (ссылка на сущность, а не enum)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_status_id")
    private ReproductiveStatus previousStatus;

    /**
     * Новый статус (ссылка на сущность, а не enum)
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "new_status_id", nullable = false)
    private ReproductiveStatus newStatus;

    /**
     * Дата изменения статуса
     */
    @Column(name = "event_date", nullable = false)
    private LocalDate eventDate;

    /**
     * Время изменения статуса
     */
    @Column(name = "event_time", nullable = false)
    @Builder.Default
    private LocalDateTime eventTime = LocalDateTime.now();

    /**
     * Основание перехода (комментарий)
     */
    @Column(columnDefinition = "TEXT")
    private String reason;

    /**
     * Ответственный сотрудник
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User responsibleUser;

    /**
     * Источник данных (вручную, автоматически, импорт и т.д.)
     * (MANUAL, AUTO_PROTOCOL, API_IMPORT, RFID_SENSOR, MOBILE_APP)
     */
    @Column(name = "data_source")
    private String dataSource;

    /**
     * Связанное событие
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event relatedEvent;

    /**
     * Дополнительные данные (JSON)
     * Например: параметры осеменения, результаты диагностики и т.д.
     */
    @Column(columnDefinition = "JSONB")
    private String metadata;

    /**
     * Количество дней в предыдущем статусе на момент перехода
     */
    @Column(name = "days_in_previous_status")
    private Integer daysInPreviousStatus;
}
