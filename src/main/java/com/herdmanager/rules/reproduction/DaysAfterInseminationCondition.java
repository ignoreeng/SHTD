package com.herdmanager.rules.reproduction;

import com.herdmanager.rules.condition.RuleCondition;
import com.herdmanager.domain.repository.AnimalRepository;
import com.herdmanager.domain.repository.ReproductiveStatusHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Map;

/**
 * Условие: Прошло N дней после осеменения (пора проверять стельность).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DaysAfterInseminationCondition implements RuleCondition {
    
    private final AnimalRepository animalRepository;
    private final ReproductiveStatusHistoryRepository statusHistoryRepository;
    
    private final int daysThreshold;
    
    public DaysAfterInseminationCondition(int daysThreshold) {
        this.daysThreshold = daysThreshold;
    }
    
    @Override
    public boolean evaluate(Long animalId, Map<String, Object> context) {
        try {
            // Получаем дату последнего осеменения
            LocalDate lastInseminationDate = getLastInseminationDate(animalId);
            
            if (lastInseminationDate == null) {
                return false;
            }
            
            long daysPassed = ChronoUnit.DAYS.between(lastInseminationDate, LocalDate.now());
            
            boolean result = daysPassed >= daysThreshold;
            
            if (result) {
                log.debug("Animal {}: {} days passed since insemination (threshold: {})", 
                         animalId, daysPassed, daysThreshold);
            }
            
            return result;
        } catch (Exception e) {
            log.error("Error evaluating days after insemination condition for animal {}", animalId, e);
            return false;
        }
    }
    
    private LocalDate getLastInseminationDate(Long animalId) {
        // TODO: Реализовать получение даты последнего осеменения из истории статусов или Insemination repository
        // Для MVP можно искать по событиям или истории статусов
        return statusHistoryRepository.findLastStatusChangeDate(animalId, "INSEMINATED");
    }
    
    @Override
    public String getDescription() {
        return "Прошло " + daysThreshold + " дней после осеменения";
    }
}
