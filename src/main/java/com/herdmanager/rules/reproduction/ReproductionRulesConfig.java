package com.herdmanager.rules.reproduction;

import com.herdmanager.rules.engine.BusinessRule;
import com.herdmanager.rules.engine.RuleEngine;
import com.herdmanager.rules.condition.RuleCondition;
import com.herdmanager.rules.action.RuleAction;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Конфигурация правил воспроизводства.
 * Регистрирует все правила в движке при старте приложения.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ReproductionRulesConfig implements CommandLineRunner {
    
    private final RuleEngine ruleEngine;
    
    @Override
    public void run(String... args) {
        log.info("Registering reproduction rules...");
        
        // Правило 1: Проверка стельности через 28 дней после осеменения
        RuleCondition inseminationCondition = new DaysAfterInseminationCondition(28);
        RuleAction pregnancyCheckAction = new CreatePregnancyCheckTaskAction(null);
        
        BusinessRule pregnancyCheckRule = BusinessRule.builder()
                .id("REPRO_PREGNANCY_CHECK_28D")
                .name("Проверка стельности через 28 дней")
                .description("Автоматическое создание задачи на проверку стельности через 28 дней после осеменения")
                .priority(1)
                .condition(inseminationCondition)
                .action(pregnancyCheckAction)
                .category(BusinessRule.RuleCategory.REPRODUCTION)
                .active(true)
                .build();
        
        ruleEngine.registerRule(pregnancyCheckRule);
        
        // Правило 2: Риск бесплодия при отсутствии осеменения через 120 дней после отела
        RuleCondition notInseminatedCondition = new NotInseminatedAfterCalvingCondition(120);
        RuleAction addToRiskAction = new AddToInfertilityRiskAction(null);
        
        BusinessRule infertilityRiskRule = BusinessRule.builder()
                .id("REPRO_INFERTILITY_RISK_120D")
                .name("Риск бесплодия: 120 дней без осеменения")
                .description("Добавление в группу риска при отсутствии осеменения через 120 дней после отела")
                .priority(2)
                .condition(notInseminatedCondition)
                .action(addToRiskAction)
                .category(BusinessRule.RuleCategory.REPRODUCTION)
                .active(true)
                .build();
        
        ruleEngine.registerRule(infertilityRiskRule);
        
        // Правило 3: Риск выбраковки при множественных осеменениях (>4)
        // TODO: Добавить условие MultipleInseminationsCondition
        
        log.info("Reproduction rules registered successfully");
    }
}
