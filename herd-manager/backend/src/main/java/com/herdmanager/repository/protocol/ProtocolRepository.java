package com.herdmanager.repository.protocol;

import com.herdmanager.domain.model.Protocol;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для протоколов воспроизводства
 */
@Repository
public interface ProtocolRepository extends JpaRepository<Protocol, Long> {

    /**
     * Поиск по коду протокола
     */
    Optional<Protocol> findByCode(String code);

    /**
     * Поиск по названию
     */
    List<Protocol> findByNameContainingIgnoreCase(String name);

    /**
     * Активные протоколы
     */
    Page<Protocol> findByActiveTrue(Pageable pageable);

    /**
     * Все активные протоколы
     */
    List<Protocol> findByActiveTrue();

    /**
     * Протоколы по типу
     */
    List<Protocol> findByProtocolType(String protocolType);

    /**
     * Протоколы для хозяйства
     */
    Page<Protocol> findByFarmId(Long farmId, Pageable pageable);

    /**
     * Протоколы созданные пользователем
     */
    Page<Protocol> findByCreatedById(Long userId, Pageable pageable);
}
