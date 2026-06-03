package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Ферма (производственная площадка)
 */
@Entity
@Table(name = "dairy_farms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DairyFarm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название фермы
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код фермы (уникальный в рамках хозяйства)
     */
    @Column(nullable = false)
    private String code;

    /**
     * Ссылка на хозяйство
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_id", nullable = false)
    private Farm farm;

    /**
     * Корпуса фермы
     */
    @OneToMany(mappedBy = "dairyFarm", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("name")
    @Builder.Default
    private java.util.List<Building> buildings = new java.util.ArrayList<>();

    /**
     * Активна ли ферма
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
