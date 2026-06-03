package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Препарат (ветеринарный)
 */
@Entity
@Table(name = "drugs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Drug {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название препарата
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код препарата (уникальный)
     */
    @Column(unique = true)
    private String code;

    /**
     * Производитель
     */
    private String manufacturer;

    /**
     * Тип препарата (вакцина, антибиотик, гормон и т.д.)
     */
    @Column(name = "drug_type")
    private String drugType;

    /**
     * Единица измерения (мл, мг, таблетки и т.д.)
     */
    @Column(name = "unit")
    private String unit;

    /**
     * Срок ожидания (молоко) в днях
     */
    @Column(name = "milk_withdrawal_days")
    private Integer milkWithdrawalDays;

    /**
     * Срок ожидания (мясо) в днях
     */
    @Column(name = "meat_withdrawal_days")
    private Integer meatWithdrawalDays;

    /**
     * Активен ли препарат
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Описание
     */
    @Column(columnDefinition = "TEXT")
    private String description;
}
