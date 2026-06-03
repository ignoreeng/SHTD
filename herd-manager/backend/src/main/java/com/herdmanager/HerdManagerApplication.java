package com.herdmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Herd Manager - Система управления стадом
 * 
 * Основная идея: все процессы предприятия строятся вокруг репродуктивного статуса животного.
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableScheduling
public class HerdManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(HerdManagerApplication.class, args);
    }
}
