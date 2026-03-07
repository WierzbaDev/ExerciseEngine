package com.wierzbadev.exerciseengine.training.application.profile;

import com.wierzbadev.exerciseengine.training.application.profile.command.UpdateUserProfile;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileException;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

        repository.save(profile);
    }
}
