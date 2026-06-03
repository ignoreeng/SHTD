package com.herdmanager.domain.veterinary;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Сущность Вакцинация.
 */
@Entity
@Table(name = "vaccinations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Дата вакцинации */
    @Column(name = "vaccination_date", nullable = false)
    private LocalDate vaccinationDate;

    /** Название вакцины */
    @Column(name = "vaccine_name", nullable = false)
    private String vaccineName;

    /** ID вакцины из справочника */
    @Column(name = "vaccine_id")
    private Long vaccineId;

    /** Серийный номер вакцины */
    @Column(name = "batch_number")
    private String batchNumber;

    /** Доза */
    @Column(name = "dose")
    private String dose;

    /** Способ введения */
    @Enumerated(EnumType.STRING)
    @Column(name = "administration_route")
    private AdministrationRoute administrationRoute;

    /** Дата следующей ревакцинации */
    @Column(name = "next_vaccination_date")
    private LocalDate nextVaccinationDate;

    /** ID ветеринара */
    @Column(name = "veterinarian_id")
    private Long veterinarianId;

    /** Комментарий */
    @Column(columnDefinition = "TEXT")
    private String notes;
}
