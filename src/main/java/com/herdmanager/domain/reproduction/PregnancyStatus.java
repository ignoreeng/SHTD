package com.herdmanager.domain.reproduction;

/**
 * Статус стельности.
 */
public enum PregnancyStatus {
    ACTIVE,   // Активная стельность
    ABORTED,  // Аборт
    LOST,     // Потеря стельности (эмбриональная смертность)
    CALVED    // Завершилась отелом
}
