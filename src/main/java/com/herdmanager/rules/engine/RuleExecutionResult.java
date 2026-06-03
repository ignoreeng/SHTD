package com.herdmanager.rules.engine;

import lombok.Builder;
import lombok.Data;
import java.util.Date;

/**
 * Результат выполнения правила.
 */
@Data
@Builder
public class RuleExecutionResult {
    
    /**
     * Идентификатор правила.
     */
    private String ruleId;
    
    /**
     * Название правила.
     */
    private String ruleName;
    
    /**
     * Идентификатор животного.
     */
    private Long animalId;
    
    /**
     * Было ли выполнено действие.
     */
    private boolean executed;
    
    /**
     * Сообщение об ошибке (если есть).
     */
    private String error;
    
    /**
     * Время выполнения.
     */
    private Date timestamp;
}
