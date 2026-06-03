package com.herdmanager.domain.model;

/**
 * Статусы задачи
 */
public enum TaskStatus {
    PENDING("Ожидает выполнения"),
    IN_PROGRESS("В выполнении"),
    COMPLETED("Выполнена"),
    CANCELLED("Отменена"),
    OVERDUE("Просрочена");

    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Проверка, является ли задача активной
     */
    public boolean isActive() {
        return this == PENDING || this == IN_PROGRESS;
    }

    /**
     * Проверка, завершена ли задача
     */
    public boolean isCompleted() {
        return this == COMPLETED;
    }
}
