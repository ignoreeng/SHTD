package com.herdmanager.kpi.model;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.math.BigDecimal;

/**
 * KPI воспроизводства.
 */
@Data
@Builder
public class ReproductionKpi {
    
    /**
     * Период расчета.
     */
    private LocalDate startDate;
    private LocalDate endDate;
    
    /**
     * Pregnancy Rate - процент стельности.
     * Количество стельных коров от числа осемененных за период.
     */
    private BigDecimal pregnancyRate;
    
    /**
     * Conception Rate - процент зачатий.
     * Количество успешных осеменений от общего числа.
     */
    private BigDecimal conceptionRate;
    
    /**
     * Heat Detection Rate - процент выявления охоты.
     */
    private BigDecimal heatDetectionRate;
    
    /**
     * Service Rate - процент обслуживания.
     * Количество осеменений от числа доступных коров.
     */
    private BigDecimal serviceRate;
    
    /**
     * Days Open - среднее количество дней яловости.
     */
    private Integer daysOpen;
    
    /**
     * Calving Interval - средний межотельный период (дни).
     */
    private Integer calvingInterval;
    
    /**
     * Pregnancy Loss Rate - процент потерь стельности.
     */
    private BigDecimal pregnancyLossRate;
    
    /**
     * Services Per Conception - среднее число осеменений на зачатие.
     */
    private BigDecimal servicesPerConception;
    
    /**
     * Age At First Calving - возраст первого отела (месяцы).
     */
    private Integer ageAtFirstCalving;
    
    /**
     * Общая численность поголовья.
     */
    private Integer totalHerdSize;
    
    /**
     * Количество дойных коров.
     */
    private Integer milkingHerdSize;
    
    /**
     * Количество стельных коров.
     */
    private Integer pregnantCount;
    
    /**
     * Количество яловых коров.
     */
    private Integer openCount;
}
