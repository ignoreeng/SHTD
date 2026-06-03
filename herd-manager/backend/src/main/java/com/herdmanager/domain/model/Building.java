package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Корпус (здание внутри фермы)
 */
@Entity
@Table(name = "buildings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название корпуса
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код корпуса (уникальный в рамках фермы)
     */
    @Column(nullable = false)
    private String code;

    /**
     * Ссылка на ферму
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dairy_farm_id", nullable = false)
    private DairyFarm dairyFarm;

    /**
     * Секции корпуса
     */
    @OneToMany(mappedBy = "building", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("name")
    @Builder.Default
    private java.util.List<Section> sections = new java.util.ArrayList<>();

    /**
     * Активен ли корпус
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
