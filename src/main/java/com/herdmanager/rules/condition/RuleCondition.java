package com.herdmanager.rules.condition;

import java.time.LocalDate;
import java.util.Map;

/**
 * Базовый интерфейс для условий бизнес-правил.
 * Условие проверяет состояние животного и возвращает true/false.
 */
public interface RuleCondition {
    
    /**
     * Проверка условия для конкретного животного.
     * @param animalId идентификатор животного
     * @param context дополнительный контекст (даты, значения и т.д.)
     * @return true если условие выполнено
     */
    boolean evaluate(Long animalId, Map<String, Object> context);
    
    /**
     * Описание условия для отображения в UI.
     */
    String getDescription();
}
