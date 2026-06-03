package com.herdmanager.economic.model;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Экономические показатели животного.
 * P&L на уровне отдельной особи.
 */
@Data
@Builder
public class AnimalEconomics {
    
    /**
     * Идентификатор животного.
     */
    private Long animalId;
    
    /**
     * Период расчета.
     */
    private LocalDate startDate;
    private LocalDate endDate;
    
    // ДОХОДЫ
    
    /**
     * Доход от продажи молока.
     */
    private BigDecimal milkIncome;
    
    /**
     * Доход от продажи телят.
     */
    private BigDecimal calfIncome;
    
    /**
     * Доход от реализации животного.
     */
    private BigDecimal saleIncome;
    
    /**
     * Общие доходы.
     */
    private BigDecimal totalIncome;
    
    // РАСХОДЫ
    
    /**
     * Стоимость кормов.
     */
    private BigDecimal feedCost;
    
    /**
     * Стоимость лечения и ветеринарии.
     */
    private BigDecimal treatmentCost;
    
    /**
     * Стоимость воспроизводства (осеменение, протоколы).
     */
    private BigDecimal reproductionCost;
    
    /**
     * Стоимость содержания (труд, амортизация, коммунальные услуги).
     */
    private BigDecimal laborCost;
    
    /**
     * Прочие расходы.
     */
    private BigDecimal otherCost;
    
    /**
     * Общие расходы.
     */
    private BigDecimal totalCost;
    
    // РЕЗУЛЬТАТ
    
    /**
     * Валовая прибыль.
     */
    private BigDecimal grossProfit;
    
    /**
     * Рентабельность (%).
     */
    private BigDecimal profitability;
    
    /**
     * Себестоимость литра молока (если есть лактация).
     */
    private BigDecimal milkCostPerLiter;
    
    /**
     * Убыток от длительного сервис-периода.
     */
    private BigDecimal daysOpenLoss;
}
