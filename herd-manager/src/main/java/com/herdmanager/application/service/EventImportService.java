package com.herdmanager.application.service;

import com.herdmanager.domain.animal.Animal;
import com.herdmanager.domain.event.Event;
import com.herdmanager.domain.event.EventType;
import com.herdmanager.infrastructure.db.AnimalRepository;
import com.herdmanager.infrastructure.db.EventRepository;
import com.herdmanager.infrastructure.parser.RawRecord;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventImportService {

    private final AnimalRepository animalRepository;
    private final EventRepository eventRepository;
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Transactional
    public int importEvents(List<RawRecord> records, String batchId) {
        int importedCount = 0;

        for (RawRecord record : records) {
            try {
                processEventRecord(record, batchId);
                importedCount++;
            } catch (Exception e) {
                log.error("Error importing event: {}", e.getMessage(), e);
            }
        }

        log.info("Imported {} events with batchId {}", importedCount, batchId);
        return importedCount;
    }

    private void processEventRecord(RawRecord record, String batchId) {
        Map<String, String> fields = record.getFields();
        
        String animalIdStr = fields.get("animal_id");
        if (animalIdStr == null || animalIdStr.isEmpty()) {
            throw new IllegalArgumentException("animal_id is required for events");
        }

        Animal animal = animalRepository.findByEarTag(animalIdStr)
            .orElseThrow(() -> new IllegalArgumentException("Animal not found: " + animalIdStr));

        String eventTypeStr = fields.get("event_type");
        if (eventTypeStr == null || eventTypeStr.isEmpty()) {
            throw new IllegalArgumentException("event_type is required");
        }

        EventType eventType = parseEventType(eventTypeStr);
        LocalDateTime eventTime = parseDateTime(fields.get("event_date"));
        String value = fields.get("value");

        Event event = Event.builder()
            .animal(animal)
            .type(eventType)
            .eventTime(eventTime != null ? eventTime : LocalDateTime.now())
            .payload(value != null ? "{\"value\": \"" + value + "\"}" : "{}")
            .sourceSystem("FILE_IMPORT")
            .batchId(batchId)
            .build();

        eventRepository.save(event);
    }

    private EventType parseEventType(String typeStr) {
        try {
            return EventType.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            log.warn("Unknown event type: {}, defaulting to MILK_RECORD", typeStr);
            return EventType.MILK_RECORD;
        }
    }

    private LocalDateTime parseDateTime(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        try {
            return LocalDateTime.parse(dateStr, dateTimeFormatter);
        } catch (Exception e) {
            try {
                return dateFormatter.parse(dateStr).atStartOfDay();
            } catch (Exception e2) {
                log.warn("Failed to parse date: {}", dateStr);
                return null;
            }
        }
    }
}
