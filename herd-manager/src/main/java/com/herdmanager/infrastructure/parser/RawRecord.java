package com.herdmanager.infrastructure.parser;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Map;

@Data
@AllArgsConstructor
public class RawRecord {
    private Map<String, String> fields;
}
