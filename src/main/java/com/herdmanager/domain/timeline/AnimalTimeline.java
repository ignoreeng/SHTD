package com.herdmanager.domain.timeline;

import com.herdmanager.domain.animal.Animal;
import com.herdmanager.domain.event.EventType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Animal Timeline.
 * Агрегированное представление всех значимых событий жизни животного.
 * Используется для быстрого формирования "цифрового двойника" и ленты событий.
 * Заполняется асинхронно при возникновении событий в других доменах.
 */
@Entity
@Table(name = "animal_timeline", indexes = {
    @Index(name = "idx_timeline_animal", columnList = "animal_id"),
    @Index(name = "idx_timeline_date", columnList = "event_date"),
    @Index(name = "idx_timeline_type", columnList = "event_type")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalTimeline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Тип события (ссылка на EventType или свой enum) */
    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private EventType eventType;

    /** Дата и время события */
    @Column(name = "event_date", nullable = false)
    private LocalDateTime eventDate;

    /** Краткое описание события для отображения в ленте */
    @Column(name = "description", nullable = false, length = 500)
    private String description;

    /** Полное описание или JSON с деталями */
    @Column(name = "details", columnDefinition = "JSONB")
    private String details;

    /** ID связанной сущности (осеменение, отел, лечение и т.д.) */
    @Column(name = "related_entity_id")
    private Long relatedEntityId;

    /** Тип связанной сущности */
    @Column(name = "related_entity_type")
    private String relatedEntityType;

    /** Пользователь, инициировавший событие */
    @Column(name = "user_id")
    private Long userId;

    /** Источник данных */
    @Column(name = "source")
    private String source;

    /** Важность события (для подсветки в ленте) */
    @Enumerated(EnumType.STRING)
    @Column(name = "importance")
    private TimelineImportance importance;

    public enum TimelineImportance {
        LOW, NORMAL, HIGH, CRITICAL
    }
}
