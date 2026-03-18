package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.identity.infrastructure.entity.OutboxUserEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringOutboxUserEvent extends JpaRepository<OutboxUserEventEntity, String> {

    List<OutboxUserEventEntity> findTop100ByProcessedFalseOrderByCreatedAtAsc();

    void deleteByKeycloakId(String keycloakId);
}
