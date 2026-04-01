package com.wierzbadev.exerciseengine.identity.application;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wierzbadev.exerciseengine.common.shared.events.UserCreatedEvent;
import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class EnsureUserExistsService {

    private final UserRepository repository;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper mapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void ensure(CurrentIdentity identity) {

        int inserted = repository.insertIfNotExists(
                User.register(
                        identity.keycloakId(),
                        identity.email(),
                        identity.username(),
                        identity.dateOfBirth()
                )
        );

        if (inserted == 1) {
            log.info("User {} has been registered", identity.keycloakId());

            User user = repository.findByKeycloakId(identity.keycloakId());

            UserCreatedEvent event = new UserCreatedEvent(identity.keycloakId());

            OutboxUserEvent outbox = new OutboxUserEvent(
                    user.getId().value(),
                    identity.keycloakId(),
                    event,
                    mapper
            );

            outboxRepository.save(outbox);

        } else {
            log.debug("User {} already exists", identity.keycloakId());
        }
    }
}
