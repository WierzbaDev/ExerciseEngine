package com.wierzbadev.exerciseengine.identity.application;

import com.wierzbadev.exerciseengine.identity.application.command.ChangeDateOfBirthCommand;
import com.wierzbadev.exerciseengine.identity.domain.CurrentUserProvider;
import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ChangeDateOfBirthUseCase {

    private final UserRepository repository;
    private final CurrentUserProvider provider;

    @Transactional
    public void execute(ChangeDateOfBirthCommand command) {
        CurrentIdentity identity = provider.getCurrentIdentity();

        User user = repository.findByKeycloakId(identity.keycloakId());
        user.changeDateOfBirth(command.newDate());

        repository.save(user);
    }
}
