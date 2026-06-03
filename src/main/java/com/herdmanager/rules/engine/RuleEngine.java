package com.herdmanager.rules.engine;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Движок бизнес-правил.
 * Регистрирует правила и выполняет их для животных.
 */
@Slf4j
@Service
public class RuleEngine {
    
    /**
     * Хранилище зарегистрированных правил.
     */
    private final Map<String, BusinessRule> rules = new ConcurrentHashMap<>();
    
    /**
     * Регистрация правила.
     */
    public void registerRule(BusinessRule rule) {
        if (rule == null || rule.getId() == null) {
            throw new IllegalArgumentException("Rule and rule ID must not be null");
        }
        rules.put(rule.getId(), rule);
        log.info("Registered rule: {} - {}", rule.getId(), rule.getName());
    }
    
    /**
     * Выполнение всех активных правил для животного.
     */
    public List<RuleExecutionResult> executeRulesForAnimal(Long animalId) {
        return executeRulesForAnimal(animalId, Collections.emptyMap());
    }
    
    /**
     * Выполнение всех активных правил для животного с контекстом.
     */
    public List<RuleExecutionResult> executeRulesForAnimal(Long animalId, Map<String, Object> context) {
        List<RuleExecutionResult> results = new ArrayList<>();
        
        List<BusinessRule> activeRules = rules.values().stream()
                .filter(BusinessRule::isActive)
                .sorted(Comparator.comparingInt(BusinessRule::getPriority))
                .collect(Collectors.toList());
        
        for (BusinessRule rule : activeRules) {
            try {
                boolean conditionMet = rule.getCondition().evaluate(animalId, context);
                
                if (conditionMet) {
                    log.debug("Rule '{}' triggered for animal {}", rule.getName(), animalId);
                    rule.getAction().execute(animalId, context);
                    
                    results.add(RuleExecutionResult.builder()
                            .ruleId(rule.getId())
                            .ruleName(rule.getName())
                            .animalId(animalId)
                            .executed(true)
                            .timestamp(new Date())
                            .build());
                }
            } catch (Exception e) {
                log.error("Error executing rule {} for animal {}", rule.getId(), animalId, e);
                results.add(RuleExecutionResult.builder()
                        .ruleId(rule.getId())
                        .ruleName(rule.getName())
                        .animalId(animalId)
                        .executed(false)
                        .error(e.getMessage())
                        .timestamp(new Date())
                        .build());
            }
        }
        
        return results;
    }
    
    /**
     * Выполнение правил конкретной категории.
     */
    public List<RuleExecutionResult> executeRulesByCategory(
            Long animalId, 
            BusinessRule.RuleCategory category,
            Map<String, Object> context) {
        
        return rules.values().stream()
                .filter(r -> r.isActive() && r.getCategory() == category)
                .sorted(Comparator.comparingInt(BusinessRule::getPriority))
                .map(rule -> {
                    try {
                        if (rule.getCondition().evaluate(animalId, context)) {
                            rule.getAction().execute(animalId, context);
                            return RuleExecutionResult.builder()
                                    .ruleId(rule.getId())
                                    .ruleName(rule.getName())
                                    .animalId(animalId)
                                    .executed(true)
                                    .timestamp(new Date())
                                    .build();
                        }
                    } catch (Exception e) {
                        log.error("Error executing rule {} for animal {}", rule.getId(), animalId, e);
                        return RuleExecutionResult.builder()
                                .ruleId(rule.getId())
                                .ruleName(rule.getName())
                                .animalId(animalId)
                                .executed(false)
                                .error(e.getMessage())
                                .timestamp(new Date())
                                .build();
                    }
                    return null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
    
    /**
     * Получить все зарегистрированные правила.
     */
    public Collection<BusinessRule> getAllRules() {
        return Collections.unmodifiableCollection(rules.values());
    }
    
    /**
     * Активировать/деактивировать правило.
     */
    public void setRuleActive(String ruleId, boolean active) {
        BusinessRule rule = rules.get(ruleId);
        if (rule != null) {
            rule.setActive(active);
            log.info("Rule {} set to active: {}", ruleId, active);
        }
    }
}
