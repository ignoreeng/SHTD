package com.herdmanager.rules.engine;

import com.herdmanager.rules.condition.RuleCondition;
import com.herdmanager.rules.action.RuleAction;
import lombok.Builder;
import lombok.Data;

/**
 * Бизнес-правило: условие + действие.
 */
@Data
@Builder
public class BusinessRule {
    
    /**
     * Уникальный идентификатор правила.
     */
    private String id;
    
    /**
     * Название правила.
     */
    private String name;
    
    /**
     * Описание правила.
     */
    private String description;
    
    /**
     * Приоритет выполнения (меньше = выше приоритет).
     */
    private int priority;
    
    /**
     * Условие выполнения правила.
     */
    private RuleCondition condition;
    
    /**
     * Действие при выполнении условия.
     */
    private RuleAction action;
    
    /**
     * Категория правила (REPRODUCTION, HEALTH, FEEDING и т.д.).
     */
    private RuleCategory category;
    
    /**
     * Активно ли правило.
     */
    private boolean active;
    
    public enum RuleCategory {
        REPRODUCTION,
        HEALTH,
        FEEDING,
        MILK,
        RISK,
        ECONOMIC,
        GENERAL
    }
}
