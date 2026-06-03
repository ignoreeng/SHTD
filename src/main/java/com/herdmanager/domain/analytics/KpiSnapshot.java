package com.herdmanager.domain.analytics;

import com.herdmanager.domain.farm.Farm;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Снимок KPI фермы за день.
 * Для быстрого построения отчетов без агрегации сырых данных.
 */
@Entity
@Table(name = "kpi_snapshots", indexes = {
    @Index(name = "idx_kpi_farm_date", columnList = "farm_id, snapshot_date")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KpiSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_id", nullable = false)
    private Farm farm;

    /** Дата снимка */
    @Column(name = "snapshot_date", nullable = false)
    private LocalDate snapshotDate;

    // ПОГОЛОВЬЕ

    @Column(name = "total_headcount")
    private Integer totalHeadcount;

    @Column(name = "milking_cows")
    private Integer milkingCows;

    @Column(name = "dry_cows")
    private Integer dryCows;

    @Column(name = "pregnant_cows")
    private Integer pregnantCows;

    @Column(name = "open_cows")
    private Integer openCows;

    @Column(name = "heifers")
    private Integer heifers;

    @Column(name = "calves")
    private Integer calves;

    // ВОСПРОИЗВОДСТВО

    @Column(name = "pregnancy_rate", precision = 5, scale = 2)
    private BigDecimal pregnancyRate;

    @Column(name = "conception_rate", precision = 5, scale = 2)
    private BigDecimal conceptionRate;

    @Column(name = "heat_detection_rate", precision = 5, scale = 2)
    private BigDecimal heatDetectionRate;

    @Column(name = "service_rate", precision = 5, scale = 2)
    private BigDecimal serviceRate;

    @Column(name = "days_open_avg")
    private Integer daysOpenAvg;

    @Column(name = "calving_interval_avg")
    private Integer calvingIntervalAvg;

    @Column(name = "services_per_conception_avg", precision = 5, scale = 2)
    private BigDecimal servicesPerConceptionAvg;

    // ПРОДУКТИВНОСТЬ

    @Column(name = "avg_daily_milk", precision = 10, scale = 2)
    private BigDecimal avgDailyMilk;

    @Column(name = "avg_fat", precision = 5, scale = 2)
    private BigDecimal avgFat;

    @Column(name = "avg_protein", precision = 5, scale = 2)
    private BigDecimal avgProtein;

    @Column(name = "avg_scc", precision = 10, scale = 0)
    private Long avgScc;

    // ЗДОРОВЬЕ

    @Column(name = "disease_count")
    private Integer diseaseCount;

    @Column(name = "culling_count")
    private Integer cullingCount;

    @Column(name = "mortality_count")
    private Integer mortalityCount;

    // ЭКОНОМИКА

    @Column(name = "feed_cost_per_day", precision = 15, scale = 2)
    private BigDecimal feedCostPerDay;

    @Column(name = "profit_per_head", precision = 15, scale = 2)
    private BigDecimal profitPerHead;
}
