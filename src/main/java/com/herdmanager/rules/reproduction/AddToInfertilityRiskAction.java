package com.herdmanager.rules.reproduction;

import com.herdmanager.rules.action.RuleAction;
import com.herdmanager.domain.service.RiskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Действие: Добавить животное в группу риска по бесплодию.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AddToInfertilityRiskAction implements RuleAction {
    
    private final RiskService riskService;
    
    @Override
    public void execute(Long animalId, Map<String, Object> context) {
        try {
            String reason = (String) context.getOrDefault("reason", "Длительный сервис-период");
            Integer riskScoreIncrease = (Integer) context.getOrDefault("riskScoreIncrease", 20);
            
            log.info("Adding animal {} to infertility risk group: {}", animalId, reason);
            
            // TODO: Вызвать сервис управления рисками
            // riskService.addRiskScore(animalId, RiskType.REPRODUCTION, riskScoreIncrease, reason);
            
            log.info("Animal {} added to infertility risk group", animalId);
        } catch (Exception e) {
            log.error("Error adding animal {} to infertility risk group", animalId, e);
            throw new RuntimeException("Failed to add to infertility risk group", e);
        }
    }
    
    @Override
    public String getDescription() {
        return "Добавить в группу риска: Бесплодие";
    }
}
