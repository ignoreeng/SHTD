package com.herdmanager.domain.integration;

/**
 * Тип интеграции.
 */
public enum IntegrationType {
    MILK_SYSTEM,    // Система доения
    FEED_SYSTEM,    // Кормораздатчик
    SCALE,          // Весовое оборудование
    RFID,           // RFID сканеры
    ACTIVITY,       // Датчики активности
    STATE_VET,      // Государственные ветсистемы
    ERP,            // Учетные системы (1С, SAP)
    WEATHER,        // Погодные сервисы
    LAB,            // Лабораторные системы
    OTHER           // Прочие
}
