package com.wierzbadev.exerciseengine.identity.application;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wierzbadev.exerciseengine.common.shared.events.UserCreatedEvent;
import com.wierzbadev.exerciseengine.identity.application.command.CompleteProfileCommand;
import com.wierzbadev.exerciseengine.identity.domain.CurrentUserProvider;
import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.domain.exception.user.UserError;
import com.wierzbadev.exerciseengine.identity.domain.exception.user.UserException;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterProfileUseCase {

    private final UserRepository repository;
    private final CurrentUserProvider service;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper mapper;

    @Transactional
    public void execute(CompleteProfileCommand command) {
        if (repository.existsByUsername(command.username())) {
            throw new UserException(UserError.USERNAME_ALREADY_EXISTS);
        }

        CurrentIdentity identity = service.getCurrentIdentity();
        String email = identity.email();

        if (repository.existsByKeycloakId(identity.keycloakId())) {
            throw new UserException(UserError.ACCOUNT_ALREADY_COMPLETED);
        }

        User user = User.register(
                identity.keycloakId(),
                email,
                command.username(),
                command.dateOfBirth()
        );

        user = repository.save(user);

        UserCreatedEvent event = new UserCreatedEvent(identity.keycloakId());


        OutboxUserEvent outbox = new OutboxUserEvent(
                user.getId().value(),
                identity.keycloakId(),
                event,
                mapper
        );

        outboxRepository.save(outbox);
    }
}
