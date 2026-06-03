package com.herdmanager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImportResponse {
    private String batchId;
    private String status;
    private Integer totalRecords;
    private Integer successCount;
    private Integer errorCount;
    private String errorMessage;
    private LocalDateTime importTime;
    private List<String> createdEntities; // Список ID созданных сущностей
}
