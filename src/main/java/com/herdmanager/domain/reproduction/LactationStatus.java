package com.herdmanager.domain.reproduction;

/**
 * Статус лактации.
 */
public enum LactationStatus {
    ACTIVE,      // Активная лактация
    DRY,         // Запущена (сухостой)
    COMPLETED,   // Завершена (новый отел или плановое завершение)
    ABORTED      // Прервана (выбраковка, падеж, аборт)
}
