package com.herdmanager.domain.reproduction;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Сущность Осеменение.
 * Хранит детальную информацию о каждой попытке осеменения.
 */
@Entity
@Table(name = "inseminations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Insemination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false)
    private Animal animal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lactation_id")
    private Lactation lactation;

    /** Дата и время осеменения */
    @Column(name = "insemination_date", nullable = false)
    private LocalDate inseminationDate;

    /** ID сотрудника, проводившего осеменение */
    @Column(name = "inseminator_id")
    private Long inseminatorId;

    /** Имя осеменатора (для простоты ввода) */
    @Column(name = "inseminator_name")
    private String inseminatorName;

    /** Партия семени (Batch Number) */
    @Column(name = "semen_batch")
    private String semenBatch;

    /** ID быка-производителя */
    @Column(name = "bull_id")
    private String bullId;

    /** Порода быка */
    @Column(name = "bull_breed")
    private String bullBreed;

    /** Тип семени: FRESH, FROZEN, SEXED */
    @Enumerated(EnumType.STRING)
    @Column(name = "semen_type")
    private SemenType semenType;

    /** ID протокола синхронизации, если использовался */
    @Column(name = "protocol_id")
    private Long protocolId;

    /** Название протокола */
    @Column(name = "protocol_name")
    private String protocolName;

    /** Результат осеменения: PENDING, PREGNANT, OPEN, ABORTED */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InseminationResult result;

    /** Дата проверки стельности */
    @Column(name = "check_date")
    private LocalDate checkDate;

    /** Метод диагностики: ULTRASOUND, PALPATION, MILK_TEST */
    @Enumerated(EnumType.STRING)
    @Column(name = "diagnosis_method")
    private DiagnosisMethod diagnosisMethod;

    /** Комментарий */
    @Column(columnDefinition = "TEXT")
    private String comment;

    public void confirmPregnant(LocalDate checkDate, DiagnosisMethod method) {
        this.result = InseminationResult.PREGNANT;
        this.checkDate = checkDate;
        this.diagnosisMethod = method;
    }

    public void markOpen() {
        this.result = InseminationResult.OPEN;
    }
}
