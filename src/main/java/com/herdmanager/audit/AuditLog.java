package com.herdmanager.audit;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Журнал аудита действий пользователей
 */
@Data
@Builder
public class AuditLog {
    
    private Long id;
    private LocalDateTime timestamp;
    private String userId;
    private String userName;
    private String action;
    private String entityType;
    private Long entityId;
    private String oldValue;
    private String newValue;
    private String ipAddress;
    private String userAgent;
    private Long farmId;
    private String sessionId;
    private Boolean isSuccess;
    private String errorMessage;
}
