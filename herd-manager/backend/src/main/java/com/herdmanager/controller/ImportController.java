package com.herdmanager.controller;

import com.herdmanager.domain.model.importer.ImportBatch;
import com.herdmanager.dto.ImportResponse;
import com.herdmanager.service.importer.ImportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/import")
@RequiredArgsConstructor
public class ImportController {

    private final ImportService importService;

    /**
     * Импорт файла с животными или событиями.
     */
    @PostMapping("/file")
    public ResponseEntity<ImportResponse> importFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") String fileType,
            @RequestParam(value = "sourceSystem", defaultValue = "CSV") String sourceSystem) {

        log.info("Загрузка файла: {}, тип: {}, источник: {}", file.getOriginalFilename(), fileType, sourceSystem);

        try {
            // Парсинг CSV файла
            List<Map<String, String>> records = parseCsvFile(file);

            // Создание пакета импорта
            ImportBatch batch = importService.createImportBatch(
                    file.getOriginalFilename(),
                    fileType,
                    sourceSystem,
                    records
            );

            // Формирование ответа
            ImportResponse response = new ImportResponse();
            response.setBatchId(batch.getBatchId());
            response.setStatus(batch.getStatus());
            response.setTotalRecords(batch.getTotalRecords());
            response.setSuccessCount(batch.getSuccessCount());
            response.setErrorCount(batch.getErrorCount());
            response.setImportTime(batch.getImportTime());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Ошибка при импорте файла", e);
            ImportResponse errorResponse = new ImportResponse();
            errorResponse.setStatus("FAILED");
            errorResponse.setErrorMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    /**
     * Получение статуса импорта.
     */
    @GetMapping("/{batchId}")
    public ResponseEntity<ImportResponse> getImportStatus(@PathVariable String batchId) {
        try {
            ImportBatch batch = importService.getImportStatus(batchId);

            ImportResponse response = new ImportResponse();
            response.setBatchId(batch.getBatchId());
            response.setStatus(batch.getStatus());
            response.setTotalRecords(batch.getTotalRecords());
            response.setSuccessCount(batch.getSuccessCount());
            response.setErrorCount(batch.getErrorCount());
            response.setErrorMessage(batch.getErrorMessage());
            response.setImportTime(batch.getImportTime());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Ошибка при получении статуса импорта", e);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Простой парсер CSV файлов.
     */
    private List<Map<String, String>> parseCsvFile(MultipartFile file) throws Exception {
        List<Map<String, String>> records = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {

            String line;
            String[] headers = null;

            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] values = line.split(",");

                if (headers == null) {
                    // Первая строка - заголовки
                    headers = values;
                    for (int i = 0; i < headers.length; i++) {
                        headers[i] = headers[i].trim().toLowerCase();
                    }
                } else {
                    // Строка данных
                    Map<String, String> record = new HashMap<>();
                    for (int i = 0; i < headers.length && i < values.length; i++) {
                        record.put(headers[i], values[i].trim());
                    }
                    records.add(record);
                }
            }
        }

        log.info("Распаршено {} записей из CSV файла", records.size());
        return records;
    }
}
