package com.herdmanager.service.reproduction;

import com.herdmanager.domain.model.Animal;
import com.herdmanager.domain.model.Event;
import com.herdmanager.domain.model.ReproductiveStatus;
import com.herdmanager.domain.model.ReproductiveStatusHistory;
import com.herdmanager.domain.model.User;
import com.herdmanager.repository.animal.AnimalRepository;
import com.herdmanager.repository.reproduction.ReproductiveStatusHistoryRepository;
import com.herdmanager.service.event.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Сервис управления репродуктивными статусами
 * Центральная бизнес-логика системы Herd Manager
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ReproductiveStatusService {

    private final AnimalRepository animalRepository;
    private final ReproductiveStatusHistoryRepository statusHistoryRepository;
    private final EventService eventService;

    /**
     * Изменение репродуктивного статуса животного
     * 
     * @param animalId идентификатор животного
     * @param newStatus новый статус
     * @param reason основание перехода
     * @param user ответственный пользователь
     * @param dataSource источник данных
     * @return обновленное животное
     */
    public Animal changeStatus(
            Long animalId,
            ReproductiveStatus newStatus,
            String reason,
            User user,
            String dataSource
    ) {
        log.info("Изменение статуса животного {}: {}", animalId, newStatus.getCode());

        Animal animal = animalRepository.findById(animalId)
                .orElseThrow(() -> new IllegalArgumentException("Животное не найдено: " + animalId));

        ReproductiveStatus currentStatus = animal.getReproductiveStatus();

        // Сохранение истории перехода
        ReproductiveStatusHistory history = ReproductiveStatusHistory.builder()
                .animal(animal)
                .previousStatus(currentStatus)
                .newStatus(newStatus)
                .eventDate(LocalDate.now())
                .reason(reason)
                .responsibleUser(user)
                .dataSource(dataSource)
                .build();

        statusHistoryRepository.save(history);

        // Обновление текущего статуса
        animal.setReproductiveStatus(newStatus);

        // Создание события
        Event statusChangeEvent = eventService.createStatusChangeEvent(
                animal,
                currentStatus,
                newStatus,
                user,
                dataSource,
                reason
        );

        history.setRelatedEvent(statusChangeEvent);
        statusHistoryRepository.save(history);

        // Автоматическая генерация задач на основе нового статуса
        // (будет реализовано в TaskEngine)

        log.info("Статус животного {} успешно изменен на {}", animalId, newStatus.getCode());

        return animalRepository.save(animal);
    }

    /**
     * Получение текущего статуса животного
     */
    public ReproductiveStatus getCurrentStatus(Long animalId) {
        Animal animal = animalRepository.findById(animalId)
                .orElseThrow(() -> new IllegalArgumentException("Животное не найдено: " + animalId));
        return animal.getReproductiveStatus();
    }

    /**
     * Получение полной истории статусов животного
     */
    public List<ReproductiveStatusHistory> getStatusHistory(Long animalId) {
        return statusHistoryRepository.findByAnimalIdOrderByEventDateDesc(animalId);
    }

    /**
     * Массовое изменение статуса для группы животных
     */
    public int bulkChangeStatus(
            List<Long> animalIds,
            ReproductiveStatus newStatus,
            String reason,
            User user,
            String dataSource
    ) {
        int updatedCount = 0;

        for (Long animalId : animalIds) {
            try {
                changeStatus(animalId, newStatus, reason, user, dataSource);
                updatedCount++;
            } catch (Exception e) {
                log.error("Ошибка изменения статуса животного {}: {}", animalId, e.getMessage());
            }
        }

        return updatedCount;
    }
}
