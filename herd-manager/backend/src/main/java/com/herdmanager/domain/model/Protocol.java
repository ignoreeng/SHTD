package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Протокол воспроизводства
 * Конструктор технологических схем (Ovsynch, Presynch и т.д.)
 */
@Entity
@Table(name = "protocols")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Protocol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название протокола
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код протокола (уникальный)
     */
    @Column(unique = true, nullable = false)
    private String code;

    /**
     * Описание протокола
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Тип протокола (синхронизация, осеменение, запуск и т.д.)
     */
    @Column(name = "protocol_type")
    private String protocolType;

    /**
     * Активен ли протокол
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Шаги протокола
     */
    @OneToMany(mappedBy = "protocol", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stepNumber")
    @Builder.Default
    private List<ProtocolStep> steps = new ArrayList<>();

    /**
     * Хозяйство, для которого создан протокол
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_id")
    private Farm farm;

    /**
     * Пользователь, создавший протокол
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;

    /**
     * Дата создания
     */
    @Column(name = "created_at")
    private LocalDate createdAt;
}
