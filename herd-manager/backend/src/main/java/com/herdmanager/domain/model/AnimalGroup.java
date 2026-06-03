package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Группа животных
 * Основная единица управления животными
 */
@Entity
@Table(name = "animal_groups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название группы
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код группы (уникальный в рамках секции)
     */
    @Column(nullable = false)
    private String code;

    /**
     * Ссылка на секцию
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id", nullable = false)
    private Section section;

    /**
     * Тип группы (доение, выращивание, откорм и т.д.)
     */
    @Column(name = "group_type")
    private String groupType;

    /**
     * Вместимость группы (головомест)
     */
    private Integer capacity;

    /**
     * Текущее количество животных
     */
    @Transient
    private Integer currentCount;

    /**
     * Активна ли группа
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Животные в группе
     */
    @OneToMany(mappedBy = "group", fetch = FetchType.LAZY)
    @Builder.Default
    private java.util.List<Animal> animals = new java.util.ArrayList<>();
}
