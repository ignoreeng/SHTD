package com.herdmanager.report;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Ежедневный управленческий отчет - главный экран руководителя
 */
@Data
@Builder
public class DailyManagementReport {
    
    private LocalDate reportDate;
    private Long farmId;
    private String farmName;
    
    // Сводные показатели
    private HerdSummary herdSummary;
    
    // Воспроизводство
    private ReproductionSummary reproductionSummary;
    private List<ProblemAnimal> breedingProblemAnimals;
    
    // Здоровье
    private HealthSummary healthSummary;
    private List<ProblemAnimal> healthProblemAnimals;
    
    // Продуктивность
    private MilkSummary milkSummary;
    private List<ProblemAnimal> productivityProblemAnimals;
    
    // Экономика
    private EconomicSummary economicSummary;
    
    // Риски
    private RiskSummary riskSummary;
    
    // Задачи
    private TaskSummary taskSummary;
    
    // Критические предупреждения
    private List<AlertSummary> criticalAlerts;
    
    // Управленческие решения
    private List<DecisionSummary> topDecisions;
    
    /**
     * Сводка по стаду
     */
    @Data
    @Builder
    public static class HerdSummary {
        private Integer totalHeadcount;
        private Integer milkingCows;
        private Integer pregnantCows;
        private Integer dryCows;
        private Integer heifers;
        private Integer calves;
        private Double averageMilkYield;
        private Double averageDaysInMilk;
    }
    
    /**
     * Сводка по воспроизводству
     */
    @Data
    @Builder
    public static class ReproductionSummary {
        private Integer inseminationsToday;
        private Integer pregnancyChecksToday;
        private Integer expectedCalvings7days;
        private Integer expectedCalvings30days;
        private Double pregnancyRate;
        private Double conceptionRate;
        private Double heatDetectionRate;
        private Integer daysOpenAverage;
        private Integer calvingIntervalAverage;
    }
    
    /**
     * Сводка по здоровью
     */
    @Data
    @Builder
    public static class HealthSummary {
        private Integer newDiseasesToday;
        private Integer treatmentsActive;
        private Integer vaccinationsDue;
        private Double diseaseIncidenceRate;
        private Double mortalityRate;
        private Double cullingRate;
    }
    
    /**
     * Сводка по молоку
     */
    @Data
    @Builder
    public static class MilkSummary {
        private Double totalMilkToday;
        private Double averageMilkPerCow;
        private Double fatPercent;
        private Double proteinPercent;
        private Double sccAverage;
        private Double milkTrend7days;
    }
    
    /**
     * Экономическая сводка
     */
    @Data
    @Builder
    public static class EconomicSummary {
        private Double dailyRevenue;
        private Double dailyExpenses;
        private Double dailyProfit;
        private Double feedCostPerLiter;
        private Double treatmentCostPerHead;
        private Double breedingCostPerHead;
    }
    
    /**
     * Сводка по рискам
     */
    @Data
    @Builder
    public static class RiskSummary {
        private Integer highRiskAnimals;
        private Integer cullingRiskAnimals;
        private Integer mortalityRiskAnimals;
        private Integer economicLossAnimals;
    }
    
    /**
     * Сводка по задачам
     */
    @Data
    @Builder
    public static class TaskSummary {
        private Integer tasksToday;
        private Integer tasksOverdue;
        private Integer tasksCompletedYesterday;
        private Double completionRate;
    }
    
    /**
     * Проблемное животное
     */
    @Data
    @Builder
    public static class ProblemAnimal {
        private Long animalId;
        private String earTag;
        private String problem;
        private String category;
        private Integer priority;
        private String recommendedAction;
        private Double economicImpact;
    }
    
    /**
     * Краткое предупреждение
     */
    @Data
    @Builder
    public static class AlertSummary {
        private Long alertId;
        private String type;
        private String severity;
        private String title;
        private String message;
        private LocalDateTime createdAt;
    }
    
    /**
     * Краткое управленческое решение
     */
    @Data
    @Builder
    public static class DecisionSummary {
        private Long decisionId;
        private String type;
        private String priority;
        private String animalNumber;
        private String recommendation;
        private Double economicImpact;
    }
}
