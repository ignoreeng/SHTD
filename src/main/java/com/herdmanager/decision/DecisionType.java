package com.herdmanager.decision;

/**
 * Типы управленческих решений
 */
public enum DecisionType {
    
    // Воспроизводство
    BREEDING_RECOMMENDATION,
    INSEMINATION_REQUIRED,
    PREGNANCY_CHECK_REQUIRED,
    DRY_OFF_RECOMMENDATION,
    CULLING_RECOMMENDATION,
    
    // Здоровье
    TREATMENT_REQUIRED,
    VETERINARY_EXAM_REQUIRED,
    ISOLATION_REQUIRED,
    LAB_TEST_REQUIRED,
    
    // Кормление
    RATION_CHANGE_REQUIRED,
    FEED_GROUP_CHANGE,
    FEED_QUALITY_ISSUE,
    
    // Экономика
    PROFITABILITY_WARNING,
    ECONOMIC_CULLING,
    INVESTMENT_REQUIRED,
    
    // Риски
    HIGH_RISK_ALERT,
    MORTALITY_RISK,
    DISEASE_OUTBREAK_RISK,
    
    // Общие
    MANAGEMENT_ACTION,
    INFORMATION
}
