package com.wierzbadev.exerciseengine.identity.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.identity.application.OutboxRepository;
import com.wierzbadev.exerciseengine.identity.application.OutboxUserEvent;
import com.wierzbadev.exerciseengine.identity.infrastructure.entity.OutboxUserEventEntity;
import com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository.SpringOutboxUserEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OutboxUserEventRepository implements OutboxRepository {

    private final SpringOutboxUserEvent repository;

    @Override
    public void save(OutboxUserEvent event) {
        repository.save(OutboxUserEventEntity.from(
                event.aggregateId(),
                event.keycloakId(),
                event.event(),
                event.mapper()
        ));
    }
}
