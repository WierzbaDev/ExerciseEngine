package com.wierzbadev.exerciseengine.training.application.adatper;

import com.wierzbadev.exerciseengine.identity.application.port.UserProfilePort;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserProfileAdapter implements UserProfilePort {


    private final UserProfileRepository repository;

    @Override
    public Optional<UserProfileDto> getUserProfile(String keycloakId) {

        return repository.findByKeycloakId(keycloakId)
                .map(this::toDto);
    }

    private UserProfileDto toDto(UserProfile profile) {
        return new UserProfileDto(
                profile.goal(),
                profile.level(),
                profile.daysPerWeek(),
                profile.sessionDuration()
        );
    }
}
