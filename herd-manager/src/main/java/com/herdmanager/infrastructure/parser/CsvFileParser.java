package com.herdmanager.infrastructure.parser;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class CsvFileParser implements FileParser {

    @Override
    public List<RawRecord> parse(InputStream inputStream) throws Exception {
        List<RawRecord> records = new ArrayList<>();
        
        try (CSVReader reader = new CSVReaderBuilder(new InputStreamReader(inputStream)).withSkipLines(1).build()) {
            String[] headers = reader.readNext();
            if (headers == null) {
                return records;
            }
            
            String[] line;
            while ((line = reader.readNext()) != null) {
                Map<String, String> fields = new HashMap<>();
                for (int i = 0; i < headers.length && i < line.length; i++) {
                    fields.put(headers[i].trim().toLowerCase(), line[i] != null ? line[i].trim() : "");
                }
                records.add(new RawRecord(fields));
            }
        }
        
        return records;
    }
}
