package com.herdmanager.rules.action;

import java.util.Map;

/**
 * Базовый интерфейс для действий бизнес-правил.
 * Действие выполняется при выполнении условия.
 */
public interface RuleAction {
    
    /**
     * Выполнение действия.
     * @param animalId идентификатор животного
     * @param context контекст выполнения
     */
    void execute(Long animalId, Map<String, Object> context);
    
    /**
     * Описание действия для отображения в UI.
     */
    String getDescription();
}
