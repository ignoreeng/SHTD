package com.herdmanager.domain.model;

import com.herdmanager.domain.enums.AnimalSpecies;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Карточка животного.
 * Основная сущность системы.
 * 
 * ВАЖНО: Управление животным строится через репродуктивный статус.
 * Все процессы (задачи, ветеринария, кормления, аналитика) привязаны к статусу.
 */
@Entity
@Table(name = "animals", indexes = {
    @Index(name = "idx_animal_internal_id", columnList = "internal_id"),
    @Index(name = "idx_animal_ear_tag", columnList = "ear_tag"),
    @Index(name = "idx_animal_rfid", columnList = "rfid"),
    @Index(name = "idx_animal_status", columnList = "reproductive_status_id"),
    @Index(name = "idx_animal_group", columnList = "group_id"),
    @Index(name = "idx_animal_species", columnList = "species"),
    @Index(name = "idx_animal_culled", columnList = "culled")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Внутренний идентификатор (уникальный в системе)
     */
    @Column(name = "internal_id", unique = true, nullable = false, length = 50)
    private String internalId;

    /**
     * Ушной номер
     */
    @Column(name = "ear_tag", length = 50)
    private String earTag;

    /**
     * Электронный идентификатор RFID
     */
    @Column(name = "rfid", length = 100)
    private String rfid;

    /**
     * Номер хозяйства (для мультихозяйственных структур)
     */
    @Column(name = "farm_number", length = 50)
    private String farmNumber;

    /**
     * Кличка животного
     */
    @Column(length = 100)
    private String name;

    /**
     * Вид животного
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AnimalSpecies species;

    /**
     * Порода
     */
    @Column(length = 100)
    private String breed;

    /**
     * Пол: true - самка, false - самец
     */
    @Column(nullable = false)
    private Boolean female;

    /**
     * Дата рождения
     */
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    /**
     * Происхождение (описание)
     */
    @Column(columnDefinition = "TEXT")
    private String origin;

    /**
     * Мать животного
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mother_id")
    private Animal mother;

    /**
     * Отец животного
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "father_id")
    private Animal father;

    /**
     * Генетические показатели (JSON)
     */
    @Column(columnDefinition = "JSONB")
    private String geneticData;

    /**
     * Текущий репродуктивный статус (ссылка на сущность, а не enum).
     * ГЛАВНАЯ СУЩНОСТЬ УПРАВЛЕНИЯ.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reproductive_status_id", nullable = false)
    private ReproductiveStatus reproductiveStatus;

    /**
     * Дата входа в текущий репродуктивный статус.
     * Критически важно для расчета Days In Status и генерации задач.
     */
    @Column(name = "status_entry_date")
    private LocalDate statusEntryDate;

    /**
     * Статус выбытия: true - выбыло, false - активно
     */
    @Column(name = "culled", nullable = false)
    @Builder.Default
    private Boolean culled = false;

    /**
     * Дата выбытия
     */
    @Column(name = "cull_date")
    private LocalDate cullDate;

    /**
     * Причина выбытия
     */
    @Column(name = "cull_reason", length = 200)
    private String cullReason;

    /**
     * Ссылка на текущую группу животных
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private AnimalGroup group;

    /**
     * История изменений репродуктивного статуса
     */
    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("eventDate DESC")
    @Builder.Default
    private List<ReproductiveStatusHistory> statusHistory = new ArrayList<>();

    /**
     * События, связанные с животным
     */
    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("eventDateTime DESC")
    @Builder.Default
    private List<Event> events = new ArrayList<>();

    /**
     * Задачи, связанные с животным
     */
    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dueDate ASC")
    @Builder.Default
    private List<Task> tasks = new ArrayList<>();

    /**
     * Возраст в днях
     */
    public int getAgeInDays() {
        return birthDate != null ?
               java.time.Period.between(birthDate, LocalDate.now()).getDays() : 0;
    }

    /**
     * Возраст в месяцах
     */
    public int getAgeInMonths() {
        return birthDate != null ?
               (int) java.time.Period.between(birthDate, LocalDate.now()).toTotalMonths() : 0;
    }

    /**
     * Расчет количества дней в текущем репродуктивном статусе.
     * Критически важно для Task Engine и KPI.
     */
    public long getDaysInCurrentStatus() {
        if (this.statusEntryDate == null) {
            return 0;
        }
        return java.time.temporal.ChronoUnit.DAYS.between(this.statusEntryDate, LocalDate.now());
    }

    /**
     * Проверка, активно ли животное в стаде
     */
    public boolean isActive() {
        return !culled && reproductiveStatus != null && reproductiveStatus.isAnimalActive();
    }

    /**
     * Проверка, является ли животное стельным
     */
    public boolean isPregnant() {
        return reproductiveStatus != null && reproductiveStatus.isPregnant();
    }

    /**
     * Проверка, является ли животное лактирующим
     */
    public boolean isLactating() {
        return reproductiveStatus != null && reproductiveStatus.isLactating();
    }

    /**
     * Проверка, готово ли животное к осеменению
     */
    public boolean isReadyForInsemination() {
        return reproductiveStatus != null && reproductiveStatus.isReadyForInsemination();
    }
}
