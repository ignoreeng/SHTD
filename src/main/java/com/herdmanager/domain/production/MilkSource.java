package com.herdmanager.domain.production;

/**
 * Источник данных о молоке.
 */
public enum MilkSource {
    MANUAL,     // Ручной ввод
    ROBOT,      // Доильный робот
    PARLOR,     // Доильный зал
    METER       // Молочный счетчик
}
