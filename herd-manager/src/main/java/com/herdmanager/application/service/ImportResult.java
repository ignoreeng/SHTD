package com.herdmanager.application.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class ImportResult {
    private String batchId;
    private int importedCount;
    private int errorCount;
    private List<String> errors;
}
