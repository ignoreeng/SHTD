package com.herdmanager.infrastructure.parser;

import org.springframework.stereotype.Component;
import java.io.InputStream;
import java.util.List;

@Component
public interface FileParser {
    List<RawRecord> parse(InputStream inputStream) throws Exception;
}
