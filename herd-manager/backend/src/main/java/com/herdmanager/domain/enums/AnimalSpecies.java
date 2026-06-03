package com.herdmanager.domain.enums;

/**
 * Виды животных, поддерживаемые системой
 */
public enum AnimalSpecies {
    CATTLE_DAIRY("КРС молочного направления"),
    CATTLE_BEEF("КРС мясного направления"),
    SHEEP("Овцы (МРС)"),
    GOAT("Козы (МРС)"),
    HORSE("Лошади");

    private final String displayName;

    AnimalSpecies(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Проверка, является ли вид КРС
     */
    public boolean isCattle() {
        return this == CATTLE_DAIRY || this == CATTLE_BEEF;
    }

    /**
     * Проверка, является ли вид МРС
     */
    public boolean isSmallRuminant() {
        return this == SHEEP || this == GOAT;
    }

    /**
     * Проверка, является ли вид молочным направлением
     */
    public boolean isDairy() {
        return this == CATTLE_DAIRY || this == GOAT;
    }
}
