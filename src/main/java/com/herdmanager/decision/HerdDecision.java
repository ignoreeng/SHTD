package com.herdmanager.decision;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * Управленческое решение, сформированное системой автоматически
 */
@Data
@Builder
public class HerdDecision {
    
    private Long id;
    private DecisionType type;
    private DecisionPriority priority;
    private String category;
    private Long animalId;
    private String animalNumber;
    private String description;
    private String recommendation;
    private Double economicImpact;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private Boolean isAccepted;
    private LocalDateTime acceptedAt;
    private String acceptedBy;
    private String reason;
}
