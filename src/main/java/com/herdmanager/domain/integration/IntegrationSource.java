package com.herdmanager.domain.integration;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Источник интеграции (внешняя система).
 */
@Entity
@Table(name = "integration_sources")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegrationSource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Название источника */
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    /** Тип: MILK_SYSTEM, FEED_SYSTEM, SCALE, RFID, STATE_VET, ERP */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IntegrationType type;

    /** URL или адрес подключения */
    @Column(name = "endpoint_url")
    private String endpointUrl;

    /** API ключ или токен */
    @Column(name = "api_key")
    private String apiKey;

    /** Логин */
    @Column(name = "username")
    private String username;

    /** Пароль */
    @Column(name = "password")
    private String password;

    /** Дополнительные настройки (JSON) */
    @Column(columnDefinition = "JSONB")
    private String configuration;

    /** Активен ли источник */
    @Column(name = "is_active")
    private Boolean active;

    /** Дата последнего успешного подключения */
    @Column(name = "last_successful_connection")
    private LocalDateTime lastSuccessfulConnection;

    /** Статус: ACTIVE, INACTIVE, ERROR */
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private IntegrationStatus status;

    /** Описание ошибок */
    @Column(columnDefinition = "TEXT")
    private String errorDescription;
}
