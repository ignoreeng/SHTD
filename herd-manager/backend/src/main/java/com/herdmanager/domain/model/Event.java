package com.herdmanager.domain.model;

import com.herdmanager.domain.enums.EventType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Событие в системе
 * Все действия регистрируются как события
 */
@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Тип события
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventType eventType;

    /**
     * Животное, связанное с событием
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id")
    private Animal animal;

    /**
     * Группа животных (для массовых событий)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private AnimalGroup group;

    /**
     * Дата и время события
     */
    @Column(name = "event_date_time", nullable = false)
    private LocalDateTime eventDateTime;

    /**
     * Описание события
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Пользователь, создавший событие
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    /**
     * Источник данных (вручную, автоматически, импорт, API и т.д.)
     */
    @Column(name = "data_source", nullable = false)
    @Builder.Default
    private String dataSource = "MANUAL";

    /**
     * Дополнительные данные (JSON)
     * Например: результат взвешивания, данные доения, препараты и т.д.
     */
    @Column(columnDefinition = "JSONB")
    private String data;

    /**
     * Геолокация (широта)
     */
    private Double latitude;

    /**
     * Геолокация (долгота)
     */
    private Double longitude;

    /**
     * Синхронизировано с облаком
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean synced = false;

    /**
     * Дата синхронизации
     */
    @Column(name = "synced_at")
    private LocalDateTime syncedAt;

    /**
     * ID записи в облачной базе
     */
    @Column(name = "cloud_id")
    private Long cloudId;
}
