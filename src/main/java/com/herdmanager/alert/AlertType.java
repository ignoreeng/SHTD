package com.herdmanager.alert;

/**
 * Типы предупреждений
 */
public enum AlertType {
    
    // Воспроизводство
    BREEDING_ALERT,
    INSEMINATION_OVERDUE,
    PREGNANCY_CHECK_OVERDUE,
    PREGNANCY_LOSS,
    CALVING_APPROACHING,
    DRY_OFF_OVERDUE,
    
    // Здоровье
    DISEASE_OUTBREAK,
    TREATMENT_OVERDUE,
    CHRONIC_DISEASE,
    MASTITIS_DETECTED,
    METABOLIC_DISORDER,
    
    // Продуктивность
    MILK_DROP,
    LOW_PRODUCTION,
    HIGH_SCC,
    ABNORMAL_MILK,
    
    // Кормление
    FEED_SHORTAGE,
    RATION_IMBALANCE,
    LOW_FEED_INTAKE,
    
    // Риски
    CULLING_RISK,
    MORTALITY_RISK,
    ECONOMIC_LOSS,
    
    // Системные
    DATA_QUALITY_ISSUE,
    TASK_OVERDUE,
    EQUIPMENT_MALFUNCTION
}
