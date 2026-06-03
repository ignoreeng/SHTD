package com.herdmanager.domain.reproduction;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность Лактация.
 * Описывает полный цикл лактации животного от отела до запуска или выбытия.
 */
@Entity
@Table(name = "lactations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lactation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    /** Номер лактации (1, 2, 3...) */
    @Column(nullable = false)
    private Integer lactationNumber;

    /** Дата отела, начавшего эту лактацию */
    @Column(name = "calving_date", nullable = false)
    private LocalDate calvingDate;

    /** Дата запуска (сухостой) */
    @Column(name = "dry_off_date")
    private LocalDate dryOffDate;

    /** Дата окончания лактации (следующий отел или выбытие) */
    @Column(name = "end_date")
    private LocalDate endDate;

    /** Пиковый надой за лактацию (кг) */
    @Column(name = "peak_milk")
    private Double peakMilk;

    /** Общий надой за лактацию (кг) */
    @Column(name = "total_milk")
    private Double totalMilk;

    /** Количество дней в молоке на текущий момент */
    @Column(name = "days_in_milk")
    private Integer daysInMilk;

    /** Статус лактации: ACTIVE, DRY, COMPLETED, ABORTED */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LactationStatus status;

    /** Связанные записи отелов (на случай осложнений или деталей) */
    @OneToMany(mappedBy = "lactation", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Calving> calvings = new ArrayList<>();

    /** Связанные записи осеменений в эту лактацию */
    @OneToMany(mappedBy = "lactation", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Insemination> inseminations = new ArrayList<>();

    /** Связанные беременности */
    @OneToMany(mappedBy = "lactation", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Pregnancy> pregnancies = new ArrayList<>();

    public void addInsemination(Insemination insemination) {
        this.inseminations.add(insemination);
        insemination.setLactation(this);
    }

    public void addPregnancy(Pregnancy pregnancy) {
        this.pregnancies.add(pregnancy);
        pregnancy.setLactation(this);
    }
}
