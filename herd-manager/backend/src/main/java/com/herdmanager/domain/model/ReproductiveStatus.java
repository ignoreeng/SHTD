package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность "Репродуктивный статус".
 * 
 * В промышленной версии статус является настраиваемым объектом, а не enum.
 * Это позволяет:
 * - разным хозяйствам использовать разные технологии
 * - добавлять новые состояния без перекомпиляции
 * - изменять бизнес-логику через конфигурацию
 * 
 * Центральная сущность системы Herd Manager.
 */
@Entity
@Table(name = "reproductive_statuses", indexes = {
    @Index(name = "idx_status_code", columnList = "code"),
    @Index(name = "idx_status_category", columnList = "category"),
    @Index(name = "idx_status_active", columnList = "is_active")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReproductiveStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Уникальный код статуса (например: HEIFER_READY, INSEMINATED, PREGNANT)
     */
    @Column(unique = true, nullable = false, length = 50)
    private String code;

    /**
     * Отображаемое название статуса
     */
    @Column(nullable = false, length = 100)
    private String name;

    /**
     * Подробное описание статуса
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Категория статуса для группировки
     * (YOUNG_STOCK, BREEDING, PREGNANCY, CALVING, LACTATION, PROBLEM, CULLING)
     */
    @Column(length = 50)
    private String category;

    /**
     * Флаг активности статуса
     * Если false, статус не может быть назначен новым животным
     */
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    /**
     * Порядок сортировки для отображения в списках и воронке
     */
    @Column(name = "sort_order")
    private Integer sortOrder;

    /**
     * Допустимые следующие статусы (бизнес-правила переходов)
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "status_transitions",
        joinColumns = @JoinColumn(name = "from_status_id"),
        inverseJoinColumns = @JoinColumn(name = "to_status_id")
    )
    @Builder.Default
    private List<ReproductiveStatus> allowedTransitions = new ArrayList<>();

    /**
     * Контрольный срок пребывания в статусе (в днях)
     * Если превышен - создается задача предупреждения
     */
    @Column(name = "control_deadline_days")
    private Integer controlDeadlineDays;

    /**
     * Шаблоны задач, создаваемые при входе в этот статус
     */
    @OneToMany(mappedBy = "triggerStatus", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<TaskTemplate> taskTemplates = new ArrayList<>();

    /**
     * KPI ограничения для этого статуса
     * (JSON с параметрами: minDays, maxDays, targetMetrics и т.д.)
     */
    @Column(columnDefinition = "JSONB")
    private String kpiConstraints;

    /**
     * Проверка, является ли статус активным (животное в стаде)
     */
    public boolean isAnimalActive() {
        return !"CULL".equals(code) && !"SALE".equals(code) && !"DEATH".equals(code);
    }

    /**
     * Проверка, является ли животное стельным
     */
    public boolean isPregnant() {
        return "PREGNANT_EARLY".equals(code) || "PREGNANT_CONFIRMED".equals(code);
    }

    /**
     * Проверка, является ли животное лактирующим
     */
    public boolean isLactating() {
        return "POST_CALVING".equals(code);
    }

    /**
     * Проверка, готово ли животное к осеменению
     */
    public boolean isReadyForInsemination() {
        return "READY_FOR_INSEMINATION".equals(code) ||
               "READY_FOR_REINSEMINATION".equals(code) ||
               "HEAT_DETECTED".equals(code);
    }
}
