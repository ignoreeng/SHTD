package com.herdmanager.service.statemachine;

import com.herdmanager.domain.enums.ReproductiveStatus;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Конфигурация конечного автомата состояний
 * Определяет допустимые переходы между репродуктивными статусами
 */
@Getter
@RequiredArgsConstructor
public enum StateMachineConfig {

    // Молодняк
    NEWBORN(ReproductiveStatus.NEWBORN, Arrays.asList(
            ReproductiveStatus.DAIRY_CALF,
            ReproductiveStatus.DEATH
    )),

    DAIRY_CALF(ReproductiveStatus.DAIRY_CALF, Arrays.asList(
            ReproductiveStatus.HEIFER_GROWING,
            ReproductiveStatus.SALE,
            ReproductiveStatus.DEATH
    )),

    HEIFER_GROWING(ReproductiveStatus.HEIFER_GROWING, Arrays.asList(
            ReproductiveStatus.READY_FOR_INSEMINATION,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    // Осеменение
    READY_FOR_INSEMINATION(ReproductiveStatus.READY_FOR_INSEMINATION, Arrays.asList(
            ReproductiveStatus.WAITING_FOR_HEAT,
            ReproductiveStatus.IN_SYNC_PROTOCOL,
            ReproductiveStatus.HEAT_DETECTED,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    WAITING_FOR_HEAT(ReproductiveStatus.WAITING_FOR_HEAT, Arrays.asList(
            ReproductiveStatus.HEAT_DETECTED,
            ReproductiveStatus.IN_SYNC_PROTOCOL,
            ReproductiveStatus.OPEN,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    IN_SYNC_PROTOCOL(ReproductiveStatus.IN_SYNC_PROTOCOL, Arrays.asList(
            ReproductiveStatus.HEAT_DETECTED,
            ReproductiveStatus.WAITING_FOR_HEAT,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    HEAT_DETECTED(ReproductiveStatus.HEAT_DETECTED, Arrays.asList(
            ReproductiveStatus.INSEMINATED,
            ReproductiveStatus.WAITING_FOR_HEAT,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    INSEMINATED(ReproductiveStatus.INSEMINATED, Arrays.asList(
            ReproductiveStatus.WAITING_PREGNANCY_CHECK,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    WAITING_PREGNANCY_CHECK(ReproductiveStatus.WAITING_PREGNANCY_CHECK, Arrays.asList(
            ReproductiveStatus.PREGNANT_EARLY,
            ReproductiveStatus.OPEN,
            ReproductiveStatus.INSEMINATED,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    // Стельность
    PREGNANT_EARLY(ReproductiveStatus.PREGNANT_EARLY, Arrays.asList(
            ReproductiveStatus.PREGNANT_CONFIRMED,
            ReproductiveStatus.OPEN,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    PREGNANT_CONFIRMED(ReproductiveStatus.PREGNANT_CONFIRMED, Arrays.asList(
            ReproductiveStatus.PREPARING_FOR_DRY,
            ReproductiveStatus.OPEN,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    // Запуск и отел
    PREPARING_FOR_DRY(ReproductiveStatus.PREPARING_FOR_DRY, Arrays.asList(
            ReproductiveStatus.DRY,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    DRY(ReproductiveStatus.DRY, Arrays.asList(
            ReproductiveStatus.CLOSE_TO_CALVING,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    CLOSE_TO_CALVING(ReproductiveStatus.CLOSE_TO_CALVING, Arrays.asList(
            ReproductiveStatus.MATERNITY_WARD,
            ReproductiveStatus.POST_CALVING,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    MATERNITY_WARD(ReproductiveStatus.MATERNITY_WARD, Arrays.asList(
            ReproductiveStatus.POST_CALVING,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    POST_CALVING(ReproductiveStatus.POST_CALVING, Arrays.asList(
            ReproductiveStatus.VOLUNTARY_WAITING_PERIOD,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    // После отела
    VOLUNTARY_WAITING_PERIOD(ReproductiveStatus.VOLUNTARY_WAITING_PERIOD, Arrays.asList(
            ReproductiveStatus.READY_FOR_REINSEMINATION,
            ReproductiveStatus.WAITING_FOR_HEAT,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    READY_FOR_REINSEMINATION(ReproductiveStatus.READY_FOR_REINSEMINATION, Arrays.asList(
            ReproductiveStatus.WAITING_FOR_HEAT,
            ReproductiveStatus.IN_SYNC_PROTOCOL,
            ReproductiveStatus.HEAT_DETECTED,
            ReproductiveStatus.OPEN,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    // Проблемные статусы
    OPEN(ReproductiveStatus.OPEN, Arrays.asList(
            ReproductiveStatus.WAITING_FOR_HEAT,
            ReproductiveStatus.IN_SYNC_PROTOCOL,
            ReproductiveStatus.HEAT_DETECTED,
            ReproductiveStatus.READY_FOR_INSEMINATION,
            ReproductiveStatus.SALE,
            ReproductiveStatus.CULL,
            ReproductiveStatus.DEATH
    )),

    // Терминальные статусы (выбытие)
    CULL(ReproductiveStatus.CULL, List.of()),
    SALE(ReproductiveStatus.SALE, List.of()),
    DEATH(ReproductiveStatus.DEATH, List.of());

    private final ReproductiveStatus status;
    private final List<ReproductiveStatus> allowedTransitions;

    /**
     * Проверка допустимости перехода
     */
    public boolean canTransitionTo(ReproductiveStatus targetStatus) {
        return allowedTransitions.contains(targetStatus);
    }

    /**
     * Получение конфигурации по статусу
     */
    public static StateMachineConfig fromStatus(ReproductiveStatus status) {
        return Arrays.stream(values())
                .filter(config -> config.status == status)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown status: " + status));
    }

    /**
     * Все допустимые переходы для статуса
     */
    public static List<ReproductiveStatus> getAllowedTransitions(ReproductiveStatus status) {
        return fromStatus(status).allowedTransitions;
    }

    /**
     * Карта всех переходов
     */
    public static Map<ReproductiveStatus, List<ReproductiveStatus>> getAllTransitionsMap() {
        return Arrays.stream(values())
                .collect(Collectors.toMap(
                        config -> config.status,
                        config -> config.allowedTransitions
                ));
    }
}
