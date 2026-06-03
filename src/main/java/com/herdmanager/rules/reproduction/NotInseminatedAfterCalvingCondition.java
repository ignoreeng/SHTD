package com.herdmanager.rules.reproduction;

import com.herdmanager.rules.condition.RuleCondition;
import com.herdmanager.domain.repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;

/**
 * Условие: Животное не осеменено через N дней после отела.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class NotInseminatedAfterCalvingCondition implements RuleCondition {
    
    private final AnimalRepository animalRepository;
    
    private final int daysThreshold;
    
    public NotInseminatedAfterCalvingCondition(int daysThreshold) {
        this.daysThreshold = daysThreshold;
    }
    
    @Override
    public boolean evaluate(Long animalId, Map<String, Object> context) {
        try {
            // Получаем дату последнего отела
            LocalDate lastCalvingDate = getLastCalvingDate(animalId);
            
            if (lastCalvingDate == null) {
                return false;
            }
            
            // Проверяем, было ли осеменение после отела
            LocalDate lastInseminationDate = getLastInseminationDate(animalId, lastCalvingDate);
            
            if (lastInseminationDate != null) {
                return false; // Уже осеменено
            }
            
            long daysPassed = ChronoUnit.DAYS.between(lastCalvingDate, LocalDate.now());
            boolean result = daysPassed >= daysThreshold;
            
            if (result) {
                log.warn("Animal {}: {} days since calving without insemination (threshold: {})", 
                        animalId, daysPassed, daysThreshold);
            }
            
            return result;
        } catch (Exception e) {
            log.error("Error evaluating not inseminated after calving condition for animal {}", animalId, e);
            return false;
        }
    }
    
    private LocalDate getLastCalvingDate(Long animalId) {
        // TODO: Реализовать получение даты последнего отела
        return animalRepository.findLastCalvingDate(animalId);
    }
    
    private LocalDate getLastInseminationDate(Long animalId, LocalDate afterDate) {
        // TODO: Реализовать получение даты осеменения после указанной даты
        return animalRepository.findLastInseminationDateAfter(animalId, afterDate);
    }
    
    @Override
    public String getDescription() {
        return "Не осеменено через " + daysThreshold + " дней после отела";
    }
}
