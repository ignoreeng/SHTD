package com.herdmanager.infrastructure.api;

import com.herdmanager.application.service.AnimalImportService;
import com.herdmanager.application.service.EventImportService;
import com.herdmanager.application.service.ImportResult;
import com.herdmanager.domain.alert.Alert;
import com.herdmanager.domain.animal.Animal;
import com.herdmanager.domain.decision.HerdDecision;
import com.herdmanager.domain.event.Event;
import com.herdmanager.infrastructure.db.AlertRepository;
import com.herdmanager.infrastructure.db.AnimalRepository;
import com.herdmanager.infrastructure.db.DecisionRepository;
import com.herdmanager.infrastructure.db.EventRepository;
import com.herdmanager.infrastructure.parser.CsvFileParser;
import com.herdmanager.infrastructure.parser.RawRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ImportController {

    private final CsvFileParser csvFileParser;
    private final AnimalImportService animalImportService;
    private final EventImportService eventImportService;
    private final AnimalRepository animalRepository;
    private final EventRepository eventRepository;
    private final DecisionRepository decisionRepository;
    private final AlertRepository alertRepository;

    @PostMapping("/import/file")
    public ResponseEntity<ImportResult> importFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String type) {
        
        try {
            String batchId = UUID.randomUUID().toString();
            List<RawRecord> records = csvFileParser.parse(file.getInputStream());
            
            int importedCount;
            if ("animals".equalsIgnoreCase(type)) {
                importedCount = animalImportService.importAnimals(records, batchId);
            } else if ("events".equalsIgnoreCase(type)) {
                importedCount = eventImportService.importEvents(records, batchId);
            } else {
                return ResponseEntity.badRequest().body(
                    ImportResult.builder()
                        .batchId(batchId)
                        .importedCount(0)
                        .errorCount(1)
                        .errors(List.of("Invalid type: " + type))
                        .build()
                );
            }
            
            return ResponseEntity.ok(
                ImportResult.builder()
                    .batchId(batchId)
                    .importedCount(importedCount)
                    .errorCount(0)
                    .errors(List.of())
                    .build()
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                ImportResult.builder()
                    .batchId("unknown")
                    .importedCount(0)
                    .errorCount(1)
                    .errors(List.of(e.getMessage()))
                    .build()
            );
        }
    }

    @GetMapping("/import/{batchId}")
    public ResponseEntity<Map<String, Object>> getImportStatus(@PathVariable String batchId) {
        Map<String, Object> result = new HashMap<>();
        result.put("batchId", batchId);
        result.put("animals", animalRepository.findAll().size());
        result.put("events", eventRepository.findAll().size());
        result.put("decisions", decisionRepository.findByBatchId(batchId).size());
        result.put("alerts", alertRepository.findByBatchId(batchId).size());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/animals/{id}")
    public ResponseEntity<Map<String, Object>> getAnimal(@PathVariable Long id) {
        Animal animal = animalRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Animal not found"));
        
        List<Event> events = eventRepository.findByAnimalId(id);
        List<HerdDecision> decisions = decisionRepository.findByAnimalId(id);
        List<Alert> alerts = alertRepository.findByAnimalId(id);
        
        Map<String, Object> result = new HashMap<>();
        result.put("animal", animal);
        result.put("events", events);
        result.put("decisions", decisions);
        result.put("alerts", alerts);
        
        return ResponseEntity.ok(result);
    }

    @GetMapping("/animals")
    public ResponseEntity<List<Animal>> getAllAnimals() {
        return ResponseEntity.ok(animalRepository.findAll());
    }
}
