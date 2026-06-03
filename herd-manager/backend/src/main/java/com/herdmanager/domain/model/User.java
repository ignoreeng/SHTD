package com.herdmanager.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Пользователь системы
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Логин
     */
    @Column(unique = true, nullable = false)
    private String username;

    /**
     * Пароль (хэш)
     */
    @Column(nullable = false)
    private String password;

    /**
     * Email
     */
    @Column(unique = true)
    private String email;

    /**
     * ФИО
     */
    @Column(name = "full_name")
    private String fullName;

    /**
     * Телефон
     */
    private String phone;

    /**
     * Должность
     */
    private String position;

    /**
     * Роль пользователя
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private UserRole role = UserRole.OPERATOR;

    /**
     * Хозяйство, к которому прикреплен пользователь
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_id")
    private Farm farm;

    /**
     * Активен ли пользователь
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    /**
     * Дата создания
     */
    @Column(name = "created_at", nullable = false)
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * Дата последнего входа
     */
    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    /**
     * Мобильное устройство ID (для push-уведомлений)
     */
    @Column(name = "device_id")
    private String deviceId;
}
