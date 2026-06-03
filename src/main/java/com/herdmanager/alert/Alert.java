package com.herdmanager.alert;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Система предупреждений и алертов
 */
@Data
@Builder
public class Alert {
    
    private Long id;
    private AlertType type;
    private AlertSeverity severity;
    private String category;
    private Long animalId;
    private String animalNumber;
    private Long farmId;
    private Long groupId;
    private String title;
    private String message;
    private String recommendedAction;
    private LocalDateTime createdAt;
    private LocalDateTime acknowledgedAt;
    private String acknowledgedBy;
    private Boolean isResolved;
    private LocalDateTime resolvedAt;
    private String resolutionNote;
    private Integer relatedTaskId;
    private Integer relatedDecisionId;
}
