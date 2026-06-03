package com.herdmanager.domain.model.importer;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Сущность, представляющая пакет импортированных данных.
 */
@Entity
@Table(name = "import_batch")
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String batchId; // Уникальный идентификатор пакета

    @Column(nullable = false)
    private String fileType; // ANIMALS или EVENTS

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private LocalDateTime importTime;

    @Column(nullable = false)
    private String status; // PENDING, PROCESSING, COMPLETED, FAILED

    private Integer totalRecords;

    private Integer successCount;

    private Integer errorCount;

    @Column(length = 2000)
    private String errorMessage;

    @Column(nullable = false)
    private String sourceSystem; // Selex, DairyComp, M-Complex, CSV, XLSX

    @OneToMany(mappedBy = "importBatch", cascade = CascadeType.ALL)
    private List<RawRecord> rawRecords;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBatchId() { return batchId; }
    public void setBatchId(String batchId) { this.batchId = batchId; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public LocalDateTime getImportTime() { return importTime; }
    public void setImportTime(LocalDateTime importTime) { this.importTime = importTime; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getTotalRecords() { return totalRecords; }
    public void setTotalRecords(Integer totalRecords) { this.totalRecords = totalRecords; }

    public Integer getSuccessCount() { return successCount; }
    public void setSuccessCount(Integer successCount) { this.successCount = successCount; }

    public Integer getErrorCount() { return errorCount; }
    public void setErrorCount(Integer errorCount) { this.errorCount = errorCount; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public String getSourceSystem() { return sourceSystem; }
    public void setSourceSystem(String sourceSystem) { this.sourceSystem = sourceSystem; }

    public List<RawRecord> getRawRecords() { return rawRecords; }
    public void setRawRecords(List<RawRecord> rawRecords) { this.rawRecords = rawRecords; }
}
