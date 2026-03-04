package com.wierzbadev.exerciseengine.identity.application;

import com.wierzbadev.exerciseengine.identity.application.command.CompleteProfileCommand;
import com.wierzbadev.exerciseengine.identity.domain.CurrentUserProvider;
import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterProfileUseCase {

    private final UserRepository repository;
    private final CurrentUserProvider service;

    public void execute(CompleteProfileCommand command) {
        if (repository.existsByUsername(command.username())) {
            throw new IllegalArgumentException("Username already exists");
        }

        CurrentIdentity identity = service.getCurrentIdentity();
        String email = identity.email();

        if (repository.existsByKeycloakId(identity.keycloakId())) {
            throw new IllegalArgumentException("KeycloakId already exists");
        }

        User user = User.register(
                identity.keycloakId(),
                email,
                command.username(),
                command.dateOfBirth()
        );

        repository.save(user);
    }
}
