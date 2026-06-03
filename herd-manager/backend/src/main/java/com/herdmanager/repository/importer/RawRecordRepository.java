package com.herdmanager.repository.importer;

import com.herdmanager.domain.model.importer.RawRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RawRecordRepository extends JpaRepository<RawRecord, Long> {
    List<RawRecord> findByImportBatchId(Long importBatchId);
}
