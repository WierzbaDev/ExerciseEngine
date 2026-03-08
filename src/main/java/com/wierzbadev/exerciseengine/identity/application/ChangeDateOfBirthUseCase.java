package com.wierzbadev.exerciseengine.identity.application;

import com.wierzbadev.exerciseengine.identity.application.command.ChangeDateOfBirthCommand;
import com.wierzbadev.exerciseengine.identity.domain.CurrentUserProvider;
import com.wierzbadev.exerciseengine.identity.domain.User;
import com.wierzbadev.exerciseengine.identity.domain.UserRepository;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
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

        log.info("Changed user's date of birth: {} for {}", user.getDateOfBirth(), identity.keycloakId());

        repository.save(user);
    }
}
