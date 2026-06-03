package com.herdmanager.domain.veterinary;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Сущность Лечение.
 */
@Entity
@Table(name = "treatments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Treatment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Связь с диагнозом */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "diagnosis_id")
    private Diagnosis diagnosis;

    /** Дата начала лечения */
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    /** Дата окончания лечения */
    @Column(name = "end_date")
    private LocalDate endDate;

    /** Название препарата */
    @Column(name = "medication_name", nullable = false)
    private String medicationName;

    /** ID препарата из справочника */
    @Column(name = "medication_id")
    private Long medicationId;

    /** Дозировка */
    @Column(name = "dosage")
    private String dosage;

    /** Способ введения: INJECTION, ORAL, TOPICAL, INTRAMAMMARY */
    @Enumerated(EnumType.STRING)
    @Column(name = "administration_route")
    private AdministrationRoute administrationRoute;

    /** Частота применения */
    @Column(name = "frequency")
    private String frequency;

    /** Срок ожидания по молоку (дни) */
    @Column(name = "milk_withdrawal_days")
    private Integer milkWithdrawalDays;

    /** Срок ожидания по мясу (дни) */
    @Column(name = "meat_withdrawal_days")
    private Integer meatWithdrawalDays;

    /** Дата окончания срока ожидания молока */
    @Column(name = "milk_withdrawal_end_date")
    private LocalDate milkWithdrawalEndDate;

    /** Дата окончания срока ожидания мяса */
    @Column(name = "meat_withdrawal_end_date")
    private LocalDate meatWithdrawalEndDate;

    /** ID ветеринара, назначившего лечение */
    @Column(name = "veterinarian_id")
    private Long veterinarianId;

    /** Комментарий */
    @Column(columnDefinition = "TEXT")
    private String notes;

    public void calculateWithdrawalDates() {
        if (this.milkWithdrawalDays != null && this.startDate != null) {
            this.milkWithdrawalEndDate = this.startDate.plusDays(this.milkWithdrawalDays);
        }
        if (this.meatWithdrawalDays != null && this.startDate != null) {
            this.meatWithdrawalEndDate = this.startDate.plusDays(this.meatWithdrawalDays);
        }
    }
}
