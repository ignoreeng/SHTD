package com.herdmanager.domain.reproduction;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Сущность Отел.
 * Детализация процесса отела, включая осложнения и результат.
 */
@Entity
@Table(name = "calvings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Calving {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lactation_id")
    private Lactation lactation;

    /** Дата и время отела */
    @Column(name = "calving_date", nullable = false)
    private LocalDate calvingDate;

    @Column(name = "calving_time")
    private LocalTime calvingTime;

    /** Номер лактации (дублирование для удобства отчетов) */
    @Column(name = "lactation_number")
    private Integer lactationNumber;

    /** Легкость отела: 1-5 (1 - легкий, 5 - очень тяжелый) */
    @Column(name = "calving_ease")
    private Integer calvingEase;

    /** Количество телят */
    @Column(name = "calf_count")
    private Integer calfCount;

    /** Количество живых телят */
    @Column(name = "live_calves")
    private Integer liveCalves;

    /** Количество мертвых телят */
    @Column(name = "dead_calves")
    private Integer deadCalves;

    /** Задержание последа (Да/Нет) */
    @Column(name = "retained_placenta")
    private Boolean retainedPlacenta;

    /** Осложнения (текстовое описание) */
    @Column(columnDefinition = "TEXT")
    private String complications;

    /** Требуется ли помощь ветеринара */
    @Column(name = "vet_assistance_required")
    private Boolean vetAssistanceRequired;

    /** Пол основного теленка (для статистики) */
    @Enumerated(EnumType.STRING)
    @Column(name = "primary_calf_sex")
    private CalfSex primaryCalfSex;

    /** Вес основного теленка при рождении */
    @Column(name = "primary_calf_weight")
    private Double primaryCalfWeight;

    public void recordComplication(String issue) {
        if (this.complications == null) {
            this.complications = issue;
        } else {
            this.complications += "; " + issue;
        }
        this.vetAssistanceRequired = true;
    }
}
