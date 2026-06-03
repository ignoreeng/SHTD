package com.herdmanager.domain.model.importer;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * Сырая запись из импортированного файла до обработки и маппинга.
 */
@Entity
@Table(name = "raw_record")
public class RawRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "import_batch_id", nullable = false)
    private ImportBatch importBatch;

    @Column(nullable = false)
    private Integer rowNumber; // Номер строки в файле

    @Column(length = 2000)
    private String originalData; // Исходные данные строки (JSON или CSV)

    @ElementCollection
    @CollectionTable(name = "raw_record_fields", joinColumns = @JoinColumn(name = "raw_record_id"))
    @MapKeyColumn(name = "field_name")
    @Column(name = "field_value")
    private Map<String, String> fields; // Мапа поле->значение после парсинга

    @Column(nullable = false)
    private String status; // PENDING, PROCESSED, FAILED

    private String errorMessage;

    private LocalDateTime processedAt;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ImportBatch getImportBatch() { return importBatch; }
    public void setImportBatch(ImportBatch importBatch) { this.importBatch = importBatch; }

    public Integer getRowNumber() { return rowNumber; }
    public void setRowNumber(Integer rowNumber) { this.rowNumber = rowNumber; }

    public String getOriginalData() { return originalData; }
    public void setOriginalData(String originalData) { this.originalData = originalData; }

    public Map<String, String> getFields() { return fields; }
    public void setFields(Map<String, String> fields) { this.fields = fields; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
}
