package com.herdmanager.service.importer;

import com.herdmanager.domain.model.importer.ImportBatch;
import com.herdmanager.domain.model.importer.RawRecord;
import com.herdmanager.repository.importer.ImportBatchRepository;
import com.herdmanager.repository.importer.RawRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ImportService {

    private final ImportBatchRepository importBatchRepository;
    private final RawRecordRepository rawRecordRepository;

    /**
     * Создает новый пакет импорта и сохраняет сырые данные.
     */
    @Transactional
    public ImportBatch createImportBatch(String fileName, String fileType, String sourceSystem, List<Map<String, String>> records) {
        String batchId = UUID.randomUUID().toString();

        ImportBatch batch = new ImportBatch();
        batch.setBatchId(batchId);
        batch.setFileName(fileName);
        batch.setFileType(fileType);
        batch.setSourceSystem(sourceSystem);
        batch.setImportTime(LocalDateTime.now());
        batch.setStatus("PROCESSING");
        batch.setTotalRecords(records.size());
        batch.setSuccessCount(0);
        batch.setErrorCount(0);

        batch = importBatchRepository.save(batch);

        // Сохраняем сырые записи
        for (int i = 0; i < records.size(); i++) {
            RawRecord rawRecord = new RawRecord();
            rawRecord.setImportBatch(batch);
            rawRecord.setRowNumber(i + 1);
            rawRecord.setFields(records.get(i));
            rawRecord.setStatus("PENDING");
            rawRecordRepository.save(rawRecord);
        }

        log.info("Создан пакет импорта: {} с {} записями", batchId, records.size());
        return batch;
    }

    /**
     * Получает статус импорта по batchId.
     */
    @Transactional(readOnly = true)
    public ImportBatch getImportStatus(String batchId) {
        return importBatchRepository.findByBatchId(batchId)
                .orElseThrow(() -> new RuntimeException("Пакет импорта не найден: " + batchId));
    }
}
