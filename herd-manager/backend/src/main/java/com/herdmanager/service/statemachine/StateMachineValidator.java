package com.herdmanager.service.statemachine;

import com.herdmanager.domain.enums.ReproductiveStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Валидатор переходов состояний
 * Проверяет допустимость переходов между репродуктивными статусами
 */
@Slf4j
@Component
public class StateMachineValidator {

    /**
     * Проверка допустимости перехода
     */
    public boolean canTransition(ReproductiveStatus fromStatus, ReproductiveStatus toStatus) {
        if (fromStatus == null) {
            // Разрешаем установку начального статуса
            return true;
        }

        try {
            StateMachineConfig config = StateMachineConfig.fromStatus(fromStatus);
            return config.canTransitionTo(toStatus);
        } catch (IllegalArgumentException e) {
            log.error("Неизвестный статус: {}", fromStatus);
            return false;
        }
    }

    /**
     * Получение всех допустимых следующих статусов
     */
    public List<ReproductiveStatus> getAllowedNextStates(ReproductiveStatus currentStatus) {
        return StateMachineConfig.getAllowedTransitions(currentStatus);
    }

    /**
     * Проверка, является ли статус терминальным (выбытие)
     */
    public boolean isTerminalStatus(ReproductiveStatus status) {
        return status == ReproductiveStatus.CULL ||
               status == ReproductiveStatus.SALE ||
               status == ReproductiveStatus.DEATH;
    }

    /**
     * Проверка, является ли животное активным (не выбывшим)
     */
    public boolean isActiveStatus(ReproductiveStatus status) {
        return !isTerminalStatus(status);
    }
}
