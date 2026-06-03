package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Секция (помещение внутри корпуса)
 */
@Entity
@Table(name = "sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название секции
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код секции (уникальный в рамках корпуса)
     */
    @Column(nullable = false)
    private String code;

    /**
     * Ссылка на корпус
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    /**
     * Группы животных в секции
     */
    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("name")
    @Builder.Default
    private java.util.List<AnimalGroup> groups = new java.util.ArrayList<>();

    /**
     * Активна ли секция
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
