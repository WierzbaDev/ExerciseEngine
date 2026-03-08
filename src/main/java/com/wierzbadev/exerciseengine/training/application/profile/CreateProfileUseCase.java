package com.wierzbadev.exerciseengine.training.application.profile;

import com.wierzbadev.exerciseengine.training.application.profile.command.CreateProfileCommand;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileException;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateProfileUseCase {

    private final UserProfileRepository repository;

    @Transactional
    public void execute(String keycloakId, CreateProfileCommand command) {

        if (repository.existsByKeycloakId(keycloakId)) {
            throw new UserProfileException(UserProfileError.USER_PROFILE_NOT_FOUND);
        }

        UserProfile profile = UserProfile.create(
                keycloakId,
                command.goal(),
                command.level(),
                command.fatigueTolerance(),
                command.daysPerWeek(),
                command.availableEquipments(),
                command.sessionDuration()
        );

        log.info("Created profile: {}", profile);

        repository.save(profile);
    }
}
