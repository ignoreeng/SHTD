package com.herdmanager.application.service;

import com.herdmanager.domain.animal.Animal;
import com.herdmanager.domain.animal.Sex;
import com.herdmanager.domain.event.Event;
import com.herdmanager.domain.event.EventType;
import com.herdmanager.infrastructure.db.AnimalRepository;
import com.herdmanager.infrastructure.db.EventRepository;
import com.herdmanager.infrastructure.parser.RawRecord;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class AnimalImportService {

    private final AnimalRepository animalRepository;
    private final EventRepository eventRepository;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Transactional
    public int importAnimals(List<RawRecord> records, String batchId) {
        List<String> errors = new ArrayList<>();
        int importedCount = 0;

        for (RawRecord record : records) {
            try {
                processAnimalRecord(record, batchId);
                importedCount++;
            } catch (Exception e) {
                log.error("Error importing animal: {}", e.getMessage(), e);
                errors.add(e.getMessage());
            }
        }

        log.info("Imported {} animals with batchId {}", importedCount, batchId);
        return importedCount;
    }

    private void processAnimalRecord(RawRecord record, String batchId) {
        Map<String, String> fields = record.getFields();
        
        String earTag = fields.get("animal_id");
        if (earTag == null || earTag.isEmpty()) {
            throw new IllegalArgumentException("animal_id is required");
        }

        Optional<Animal> existingAnimal = animalRepository.findByEarTag(earTag);
        
        Animal animal;
        if (existingAnimal.isPresent()) {
            animal = existingAnimal.get();
            updateAnimal(animal, fields);
        } else {
            animal = createAnimal(fields);
        }
        
        animal.setFarmId(1L); // Default farm ID for MVP
        animalRepository.save(animal);
    }

    private Animal createAnimal(Map<String, String> fields) {
        return Animal.builder()
            .earTag(fields.get("animal_id"))
            .rfid(fields.get("rfid"))
            .birthDate(parseDate(fields.get("birth_date")))
            .sex(parseSex(fields.get("sex")))
            .breed(fields.get("breed"))
            .status("ACTIVE")
            .build();
    }

    private void updateAnimal(Animal animal, Map<String, String> fields) {
        if (fields.get("rfid") != null && !fields.get("rfid").isEmpty()) {
            animal.setRfid(fields.get("rfid"));
        }
        if (fields.get("birth_date") != null && !fields.get("birth_date").isEmpty()) {
            animal.setBirthDate(parseDate(fields.get("birth_date")));
        }
        if (fields.get("sex") != null && !fields.get("sex").isEmpty()) {
            animal.setSex(parseSex(fields.get("sex")));
        }
        if (fields.get("breed") != null && !fields.get("breed").isEmpty()) {
            animal.setBreed(fields.get("breed"));
        }
    }

    private Sex parseSex(String sexStr) {
        if (sexStr == null || sexStr.isEmpty()) {
            return Sex.FEMALE; // Default to female for dairy
        }
        return sexStr.equalsIgnoreCase("M") || sexStr.equalsIgnoreCase("MALE") 
            ? Sex.MALE : Sex.FEMALE;
    }

    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, dateFormatter);
        } catch (Exception e) {
            log.warn("Failed to parse date: {}", dateStr);
            return null;
        }
    }
}
