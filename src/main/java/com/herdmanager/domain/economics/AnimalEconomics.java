package com.herdmanager.domain.economics;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Экономические показатели животного.
 * Персональный P&L для каждой головы.
 */
@Entity
@Table(name = "animal_economics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalEconomics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false, unique = true)
    private Animal animal;

    /** Расчетный период (месяц/год) */
    @Column(name = "period_month")
    private Integer periodMonth;

    @Column(name = "period_year")
    private Integer periodYear;

    // ДОХОДЫ

    /** Доход от молока */
    @Column(name = "milk_income", precision = 15, scale = 2)
    private BigDecimal milkIncome;

    /** Доход от реализации теленка */
    @Column(name = "calf_income", precision = 15, scale = 2)
    private BigDecimal calfIncome;

    /** Доход от продажи на мясо/живым весом */
    @Column(name = "sale_income", precision = 15, scale = 2)
    private BigDecimal saleIncome;

    /** Прочие доходы */
    @Column(name = "other_income", precision = 15, scale = 2)
    private BigDecimal otherIncome;

    /** Итого доходов */
    @Column(name = "total_income", precision = 15, scale = 2)
    private BigDecimal totalIncome;

    // РАСХОДЫ

    /** Стоимость кормов */
    @Column(name = "feed_cost", precision = 15, scale = 2)
    private BigDecimal feedCost;

    /** Стоимость лечения и ветеринарии */
    @Column(name = "treatment_cost", precision = 15, scale = 2)
    private BigDecimal treatmentCost;

    /** Стоимость воспроизводства (осеменение, протоколы) */
    @Column(name = "reproduction_cost", precision = 15, scale = 2)
    private BigDecimal reproductionCost;

    /** Стоимость содержания (амортизация, коммунальные услуги) */
    @Column(name = "housing_cost", precision = 15, scale = 2)
    private BigDecimal housingCost;

    /** Стоимость труда (зарплата на голову) */
    @Column(name = "labor_cost", precision = 15, scale = 2)
    private BigDecimal laborCost;

    /** Прочие расходы */
    @Column(name = "other_cost", precision = 15, scale = 2)
    private BigDecimal otherCost;

    /** Итого расходов */
    @Column(name = "total_cost", precision = 15, scale = 2)
    private BigDecimal totalCost;

    // РЕЗУЛЬТАТ

    /** Валовая прибыль */
    @Column(name = "gross_profit", precision = 15, scale = 2)
    private BigDecimal grossProfit;

    /** Чистая прибыль */
    @Column(name = "net_profit", precision = 15, scale = 2)
    private BigDecimal netProfit;

    /** Дата последнего пересчета */
    @Column(name = "last_calculated")
    private LocalDate lastCalculated;

    public void calculateTotals() {
        this.totalIncome = sum(milkIncome, calfIncome, saleIncome, otherIncome);
        this.totalCost = sum(feedCost, treatmentCost, reproductionCost, housingCost, laborCost, otherCost);
        this.grossProfit = totalIncome != null && totalCost != null ? totalIncome.subtract(totalCost) : null;
        this.netProfit = grossProfit; // Для упрощения пока равна валовой
    }

    private BigDecimal sum(BigDecimal... values) {
        BigDecimal result = BigDecimal.ZERO;
        for (BigDecimal v : values) {
            if (v != null) {
                result = result.add(v);
            }
        }
        return result;
    }
}
