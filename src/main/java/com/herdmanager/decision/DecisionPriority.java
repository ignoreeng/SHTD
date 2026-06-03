package com.herdmanager.decision;

/**
 * Приоритет управленческого решения
 */
public enum DecisionPriority {
    
    CRITICAL,    // Требует немедленного действия
    HIGH,        // Требует действия в течение 24 часов
    MEDIUM,      // Требует действия в течение недели
    LOW,         // Информационное, плановое действие
    INFORMATIONAL // Просто информация для сведения
}
