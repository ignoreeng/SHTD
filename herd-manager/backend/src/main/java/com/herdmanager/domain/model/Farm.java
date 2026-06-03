package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

/**
 * Хозяйство (юридическое лицо или обособленное подразделение)
 */
@Entity
@Table(name = "farms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Farm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название хозяйства
     */
    @Column(nullable = false)
    private String name;

    /**
     * Код хозяйства (уникальный)
     */
    @Column(unique = true, nullable = false)
    private String code;

    /**
     * Адрес
     */
    private String address;

    /**
     * Телефон
     */
    private String phone;

    /**
     * Email
     */
    private String email;

    /**
     * ИНН
     */
    private String inn;

    /**
     * КПП
     */
    private String kpp;

    /**
     * Активно ли хозяйство
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Фермы, входящие в хозяйство
     */
    @OneToMany(mappedBy = "farm", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("name")
    @Builder.Default
    private java.util.List<DairyFarm> dairyFarms = new java.util.ArrayList<>();

    /**
     * Общее поголовье
     */
    @Transient
    private Integer totalHeadcount;
}
