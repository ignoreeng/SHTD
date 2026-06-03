package com.herdmanager.domain.model;

/**
 * Роли пользователей в системе
 */
public enum UserRole {
    ADMIN("Администратор системы"),
    MANAGER("Управляющий хозяйством"),
    VETERINARIAN("Ветеринарный врач"),
    ZOOTECHNICIAN("Зоотехник"),
    INSEMINATOR("Техник по осеменению"),
    OPERATOR("Оператор"),
    WORKER("Рабочий"),
    VIEWER("Наблюдатель (только чтение)");

    private final String displayName;

    UserRole(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Проверка, имеет ли пользователь права на запись
     */
    public boolean canWrite() {
        return this != VIEWER;
    }

    /**
     * Проверка, имеет ли пользователь административные права
     */
    public boolean isAdmin() {
        return this == ADMIN || this == MANAGER;
    }

    /**
     * Проверка, имеет ли пользователь ветеринарные права
     */
    public boolean isVeterinary() {
        return this == VETERINARIAN || this == ADMIN || this == MANAGER;
    }

    /**
     * Проверка, имеет ли пользователь права на осеменение
     */
    public boolean canInseminate() {
        return this == INSEMINATOR || 
               this == VETERINARIAN || 
               this == ZOOTECHNICIAN ||
               this == ADMIN ||
               this == MANAGER;
    }
}
