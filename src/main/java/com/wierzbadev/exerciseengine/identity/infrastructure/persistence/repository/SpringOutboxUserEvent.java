package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.identity.infrastructure.entity.OutboxUserEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringOutboxUserEvent extends JpaRepository<OutboxUserEventEntity, UUID> {

    List<OutboxUserEventEntity> findTop100ByProcessedFalseOrderByCreatedAtAsc();

    void deleteByKeycloakId(String keycloakId);
}
