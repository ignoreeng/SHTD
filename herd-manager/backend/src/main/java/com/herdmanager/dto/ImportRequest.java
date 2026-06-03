package com.herdmanager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImportRequest {
    private String fileType; // ANIMALS или EVENTS
    private String sourceSystem; // Selex, DairyComp, M-Complex, CSV, XLSX
}
