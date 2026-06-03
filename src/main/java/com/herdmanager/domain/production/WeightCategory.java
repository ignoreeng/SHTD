package com.herdmanager.domain.production;

/**
 * Категория взвешивания.
 */
public enum WeightCategory {
    BIRTH,    // Вес при рождении
    WEANING,  // Вес при отъеме
    GROWTH,   // Контрольное взвешивание выращивания
    ADULT,    // Взвешивание взрослого поголовья
    CULL,     // Вес при выбраковке
    PRE_SLAUGHTER // Предубойное взвешивание
}
