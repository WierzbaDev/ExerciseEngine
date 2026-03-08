package com.wierzbadev.exerciseengine.training.application.profile;

import com.wierzbadev.exerciseengine.training.application.profile.command.UpdateUserProfile;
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
public class ChangeProfileUseCase {

    private final UserProfileRepository repository;

    @Transactional
    public void execute(String keycloakId, UpdateUserProfile cmd) {

        UserProfile profile = repository.findByKeycloakId(keycloakId)
                .orElseThrow(() -> new UserProfileException(UserProfileError.USER_PROFILE_NOT_FOUND));

        profile.update(
                cmd.goal(),
                cmd.level(),
                cmd.fatigueTolerance(),
                cmd.daysPerWeek(),
                cmd.availableEquipments(),
                cmd.sessionDuration()
        );

        log.info("Changed profile for {}", keycloakId);

        repository.save(profile);
    }
}
