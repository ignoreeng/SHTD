package com.herdmanager.domain.production;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Запись веса.
 * Используется для контроля роста молодняка, откорма и оценки состояния взрослых животных.
 */
@Entity
@Table(name = "weight_records", indexes = {
    @Index(name = "idx_weight_animal_date", columnList = "animal_id, measurement_date")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeightRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Вес (кг) */
    @Column(nullable = false)
    private Double weight;

    /** Дата измерения */
    @Column(name = "measurement_date", nullable = false)
    private LocalDate measurementDate;

    /** Источник данных: MANUAL, SCALE_AUTO, WALK_OVER_SCALE */
    @Enumerated(EnumType.STRING)
    @Column(name = "source")
    private WeightSource source;

    /** ID весового оборудования */
    @Column(name = "scale_id")
    private String scaleId;

    /** Категория веса: BIRTH, WEANING, GROWTH, ADULT, CULL */
    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private WeightCategory category;

    /** Комментарий */
    @Column(columnDefinition = "TEXT")
    private String comment;

    /** Прирост с последнего взвешивания (вычисляется сервисом, но можно кэшировать) */
    @Column(name = "gain_since_last")
    private Double gainSinceLast;
}
