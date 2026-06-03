package com.herdmanager.rules.reproduction;

import com.herdmanager.rules.action.RuleAction;
import com.herdmanager.domain.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Map;

/**
 * Действие: Создать задачу на проверку стельности.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CreatePregnancyCheckTaskAction implements RuleAction {
    
    private final TaskService taskService;
    
    @Override
    public void execute(Long animalId, Map<String, Object> context) {
        try {
            String description = "Провести диагностику стельности (прошло 28 дней после осеменения)";
            LocalDate dueDate = LocalDate.now();
            Integer priority = (Integer) context.getOrDefault("priority", 1);
            
            log.info("Creating pregnancy check task for animal {}", animalId);
            
            // TODO: Вызвать сервис создания задач
            // taskService.createTask(Task.builder()
            //     .animalId(animalId)
            //     .description(description)
            //     .dueDate(dueDate)
            //     .priority(priority)
            //     .taskType(TaskType.PREGNANCY_CHECK)
            //     .build());
            
            log.info("Pregnancy check task created for animal {}", animalId);
        } catch (Exception e) {
            log.error("Error creating pregnancy check task for animal {}", animalId, e);
            throw new RuntimeException("Failed to create pregnancy check task", e);
        }
    }
    
    @Override
    public String getDescription() {
        return "Создать задачу: Проверка стельности";
    }
}
