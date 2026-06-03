package com.herdmanager.domain.risk;

import com.herdmanager.domain.animal.Animal;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Оценка рисков по животному.
 * Используется для AI-моделей и раннего предупреждения проблем.
 */
@Entity
@Table(name = "risk_scores", indexes = {
    @Index(name = "idx_risk_animal", columnList = "animal_id"),
    @Index(name = "idx_risk_level", columnList = "overall_risk_level")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "animal_id", nullable = false, unique = true)
    private Animal animal;

    /** Дата расчета */
    @Column(name = "calculation_date", nullable = false)
    private LocalDate calculationDate;

    /** Общий уровень риска: LOW, MEDIUM, HIGH, CRITICAL */
    @Enumerated(EnumType.STRING)
    @Column(name = "overall_risk_level", nullable = false)
    private RiskLevel overallRiskLevel;

    /** Общий балл риска (0-100) */
    @Column(name = "overall_score")
    private Integer overallScore;

    // КОМПОНЕНТЫ РИСКА

    /** Риск репродуктивных проблем */
    @Column(name = "reproduction_risk_score")
    private Integer reproductionRiskScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "reproduction_risk_level")
    private RiskLevel reproductionRiskLevel;

    /** Риск заболевания */
    @Column(name = "disease_risk_score")
    private Integer diseaseRiskScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "disease_risk_level")
    private RiskLevel diseaseRiskLevel;

    /** Риск выбраковки */
    @Column(name = "culling_risk_score")
    private Integer cullingRiskScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "culling_risk_level")
    private RiskLevel cullingRiskLevel;

    /** Риск падежа */
    @Column(name = "mortality_risk_score")
    private Integer mortalityRiskScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "mortality_risk_level")
    private RiskLevel mortalityRiskLevel;

    /** Риск снижения продуктивности */
    @Column(name = "productivity_risk_score")
    private Integer productivityRiskScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "productivity_risk_level")
    private RiskLevel productivityRiskLevel;

    /** Флаг группы риска */
    @Column(name = "is_at_risk")
    private Boolean atRisk;

    /** Основные факторы риска (JSON или текст) */
    @Column(columnDefinition = "TEXT")
    private String riskFactors;

    /** Рекомендации */
    @Column(columnDefinition = "TEXT")
    private String recommendations;

    public void evaluateOverall() {
        int maxScore = getMaxScore();
        this.overallScore = maxScore;
        this.atRisk = maxScore >= 60;

        if (maxScore >= 80) {
            this.overallRiskLevel = RiskLevel.CRITICAL;
        } else if (maxScore >= 60) {
            this.overallRiskLevel = RiskLevel.HIGH;
        } else if (maxScore >= 40) {
            this.overallRiskLevel = RiskLevel.MEDIUM;
        } else {
            this.overallRiskLevel = RiskLevel.LOW;
        }
    }

    private int getMaxScore() {
        int max = 0;
        if (reproductionRiskScore != null) max = Math.max(max, reproductionRiskScore);
        if (diseaseRiskScore != null) max = Math.max(max, diseaseRiskScore);
        if (cullingRiskScore != null) max = Math.max(max, cullingRiskScore);
        if (mortalityRiskScore != null) max = Math.max(max, mortalityRiskScore);
        if (productivityRiskScore != null) max = Math.max(max, productivityRiskScore);
        return max;
    }
}
