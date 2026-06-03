package com.herdmanager.domain.reproduction;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Сущность Стельность.
 * Отдельный объект для мониторинга беременности, включая потери.
 */
@Entity
@Table(name = "pregnancies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pregnancy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lactation_id")
    private Lactation lactation;

    /** Связь с успешным осеменением */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insemination_id")
    private Insemination insemination;

    /** Дата подтверждения стельности */
    @Column(name = "confirmation_date", nullable = false)
    private LocalDate confirmationDate;

    /** Ожидаемая дата отела */
    @Column(name = "expected_calving_date", nullable = false)
    private LocalDate expectedCalvingDate;

    /** Статус стельности: ACTIVE, ABORTED, LOST, CALVED */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PregnancyStatus status;

    /** Дата аборта или потери стельности */
    @Column(name = "loss_date")
    private LocalDate lossDate;

    /** Причина потери (если была) */
    @Column(name = "loss_reason")
    private String lossReason;

    /** Срок стельности на момент потери (дней) */
    @Column(name = "loss_days")
    private Integer lossDays;

    /** Фактическая дата отела (заполняется при отеле) */
    @Column(name = "actual_calving_date")
    private LocalDate actualCalvingDate;

    /** Количество дней стельности на текущий момент */
    @Column(name = "days_pregnant")
    private Integer daysPregnant;

    public void markAborted(LocalDate date, String reason, int days) {
        this.status = PregnancyStatus.ABORTED;
        this.lossDate = date;
        this.lossReason = reason;
        this.lossDays = days;
    }

    public void markCalved(LocalDate date) {
        this.status = PregnancyStatus.CALVED;
        this.actualCalvingDate = date;
    }
}
