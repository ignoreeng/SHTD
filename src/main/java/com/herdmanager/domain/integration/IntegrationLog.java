package com.herdmanager.domain.integration;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Журнал выполнения интеграционных задач.
 */
@Entity
@Table(name = "integration_logs", indexes = {
    @Index(name = "idx_integration_source", columnList = "source_id"),
    @Index(name = "idx_integration_status", columnList = "status"),
    @Index(name = "idx_integration_date", columnList = "execution_date")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegrationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_id", nullable = false)
    private IntegrationSource source;

    /** Дата и время выполнения */
    @Column(name = "execution_date", nullable = false)
    private LocalDateTime executionDate;

    /** Тип операции: SYNC, IMPORT, EXPORT */
    @Enumerated(EnumType.STRING)
    @Column(name = "operation_type")
    private OperationType operationType;

    /** Статус: SUCCESS, PARTIAL, FAILED */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IntegrationJobStatus status;

    /** Количество обработанных записей */
    @Column(name = "records_processed")
    private Integer recordsProcessed;

    /** Количество ошибок */
    @Column(name = "error_count")
    private Integer errorCount;

    /** Сообщение об ошибке */
    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    /** Время выполнения (мс) */
    @Column(name = "duration_ms")
    private Long durationMs;

    /** Детали выполнения (JSON) */
    @Column(columnDefinition = "JSONB")
    private String details;
}
