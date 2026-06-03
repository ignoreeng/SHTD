package com.herdmanager.domain.reproduction;

/**
 * Результат осеменения.
 */
public enum InseminationResult {
    PENDING,   // Ожидание проверки
    PREGNANT,  // Стельность подтверждена
    OPEN,      // Яловая (не стельная)
    ABORTED    // Аборт после подтверждения
}
