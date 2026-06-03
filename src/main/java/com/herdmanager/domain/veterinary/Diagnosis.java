package com.herdmanager.domain.veterinary;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Сущность Заболевание/Диагноз.
 */
@Entity
@Table(name = "diagnoses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diagnosis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Дата постановки диагноза */
    @Column(name = "diagnosis_date", nullable = false)
    private LocalDate diagnosisDate;

    /** Код заболевания по справочнику */
    @Column(name = "disease_code", nullable = false)
    private String diseaseCode;

    /** Название заболевания */
    @Column(name = "disease_name", nullable = false)
    private String diseaseName;

    /** Категория: INFECTIOUS, METABOLIC, REPRODUCTIVE, DIGESTIVE, RESPIRATORY, OTHER */
    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private DiseaseCategory category;

    /** Статус: ACTIVE, RECOVERED, CHRONIC, FATAL */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DiagnosisStatus status;

    /** ID ветеринара */
    @Column(name = "veterinarian_id")
    private Long veterinarianId;

    /** Описание симптомов */
    @Column(columnDefinition = "TEXT")
    private String symptoms;

    /** Примечания */
    @Column(columnDefinition = "TEXT")
    private String notes;

    /** Дата выздоровления или летального исхода */
    @Column(name = "resolution_date")
    private LocalDate resolutionDate;

    /** Исход: RECOVERED, CULLED, DIED */
    @Enumerated(EnumType.STRING)
    @Column(name = "outcome")
    private Outcome outcome;
}
