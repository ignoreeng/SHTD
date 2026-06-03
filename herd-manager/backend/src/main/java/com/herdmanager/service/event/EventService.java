package com.herdmanager.service.event;

import com.herdmanager.domain.enums.EventType;
import com.herdmanager.domain.model.ReproductiveStatus;
import com.herdmanager.domain.model.Animal;
import com.herdmanager.domain.model.Event;
import com.herdmanager.domain.model.User;
import com.herdmanager.repository.event.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Сервис управления событиями
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EventService {

    private final EventRepository eventRepository;

    /**
     * Создание события изменения репродуктивного статуса
     */
    public Event createStatusChangeEvent(
            Animal animal,
            ReproductiveStatus previousStatus,
            ReproductiveStatus newStatus,
            User user,
            String dataSource,
            String reason
    ) {
        Map<String, Object> data = new HashMap<>();
        data.put("previousStatus", previousStatus != null ? previousStatus.name() : null);
        data.put("newStatus", newStatus.name());
        data.put("reason", reason);

        Event event = Event.builder()
                .eventType(EventType.STATUS_CHANGED)
                .animal(animal)
                .eventDateTime(LocalDateTime.now())
                .description(String.format("Изменение статуса: %s -> %s. Причина: %s",
                        previousStatus != null ? previousStatus.getDisplayName() : "N/A",
                        newStatus.getDisplayName(),
                        reason != null ? reason : "N/A"))
                .user(user)
                .dataSource(dataSource)
                .data(data.toString())
                .build();

        return eventRepository.save(event);
    }

    /**
     * Создание произвольного события
     */
    public Event createEvent(
            EventType eventType,
            Animal animal,
            String description,
            User user,
            String dataSource,
            Map<String, Object> additionalData
    ) {
        Event event = Event.builder()
                .eventType(eventType)
                .animal(animal)
                .eventDateTime(LocalDateTime.now())
                .description(description)
                .user(user)
                .dataSource(dataSource)
                .data(additionalData != null ? additionalData.toString() : null)
                .build();

        return eventRepository.save(event);
    }

    /**
     * Создание события для группы животных
     */
    public Event createGroupEvent(
            EventType eventType,
            Long groupId,
            String description,
            User user,
            String dataSource
    ) {
        Event event = Event.builder()
                .eventType(eventType)
                .group(com.herdmanager.domain.model.AnimalGroup.builder().id(groupId).build())
                .eventDateTime(LocalDateTime.now())
                .description(description)
                .user(user)
                .dataSource(dataSource)
                .build();

        return eventRepository.save(event);
    }
}
