package com.herdmanager.domain.production;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Запись удоя.
 * Основная сущность для сбора данных о молочной продуктивности.
 * Ожидается большой объем данных, потребуется партиционирование в продакшене.
 */
@Entity
@Table(name = "milk_records", indexes = {
    @Index(name = "idx_milk_animal_date", columnList = "animal_id, record_date"),
    @Index(name = "idx_milk_date", columnList = "record_date")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Дата записи */
    @Column(name = "record_date", nullable = false)
    private LocalDate recordDate;

    /** Время доения (если почасовое) */
    @Column(name = "record_time")
    private LocalTime recordTime;

    /** Номер доения (1, 2, 3...) */
    @Column(name = "milking_number")
    private Integer milkingNumber;

    /** Надой за доение (кг/литров) */
    @Column(name = "milk_yield", nullable = false)
    private Double milkYield;

    /** Жир (%) */
    @Column(name = "fat", precision = 5, scale = 2)
    private Double fat;

    /** Белок (%) */
    @Column(name = "protein", precision = 5, scale = 2)
    private Double protein;

    /** Лактоза (%) */
    @Column(name = "lactose", precision = 5, scale = 2)
    private Double lactose;

    /** Соматические клетки (тыс./мл) */
    @Column(name = "scc")
    private Long scc;

    /** Электропроводность (мСм/см) */
    @Column(name = "conductivity", precision = 5, scale = 2)
    private Double conductivity;

    /** Источник данных: MANUAL, ROBOT, PARLOR */
    @Enumerated(EnumType.STRING)
    @Column(name = "source")
    private MilkSource source;

    /** ID доильного места/робота */
    @Column(name = "equipment_id")
    private String equipmentId;

    /** Флаг качества пробы */
    @Column(name = "is_valid_sample")
    private Boolean validSample;

    public void updateQualityMetrics(Double fat, Double protein, Long scc) {
        this.fat = fat;
        this.protein = protein;
        this.scc = scc;
    }
}
