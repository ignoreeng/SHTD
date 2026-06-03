package com.herdmanager.domain.enums;

/**
 * Типы событий в системе
 */
public enum EventType {
    // Рождение и идентификация
    BIRTH("Рождение"),
    RFID_ASSIGNMENT("Присвоение RFID"),
    IDENTIFICATION("Идентификация"),
    
    // Перемещения
    GROUP_TRANSFER("Перевод между группами"),
    FACILITY_TRANSFER("Перевод между фермами"),
    
    // Воспроизводство
    HEAT_DETECTION("Выявление охоты"),
    INSEMINATION("Осеменение"),
    PREGNANCY_CHECK("Проверка стельности"),
    PREGNANCY_CONFIRMED("Подтверждение стельности"),
    PREGNANCY_LOSS("Потеря стельности"),
    ABORTION("Аборт"),
    DRY_OFF("Запуск"),
    CALVING("Отел"),
    EMBRYO_TRANSFER("Эмбриотрансфер"),
    
    // Здоровье
    VACCINATION("Вакцинация"),
    TREATMENT("Лечение"),
    DIAGNOSIS("Диагностика"),
    SURGERY("Хирургическое вмешательство"),
    LAB_TEST("Лабораторное исследование"),
    
    // Продуктивность
    MILKING("Доение"),
    WEIGHING("Взвешивание"),
    FEEDING("Кормление"),
    
    // Выбытие
    CULLING("Выбраковка"),
    SALE("Продажа"),
    DEATH("Падеж"),
    
    // Изменение статуса
    STATUS_CHANGED("Изменение репродуктивного статуса");

    private final String displayName;

    EventType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Проверка, является ли событие воспроизводительным
     */
    public boolean isReproductive() {
        return this == HEAT_DETECTION || 
               this == INSEMINATION || 
               this == PREGNANCY_CHECK || 
               this == PREGNANCY_CONFIRMED ||
               this == PREGNANCY_LOSS ||
               this == ABORTION ||
               this == DRY_OFF ||
               this == CALVING ||
               this == EMBRYO_TRANSFER;
    }

    /**
     * Проверка, является ли событие ветеринарным
     */
    public boolean isVeterinary() {
        return this == VACCINATION || 
               this == TREATMENT || 
               this == DIAGNOSIS || 
               this == SURGERY || 
               this == LAB_TEST;
    }
}
