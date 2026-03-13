package com.wierzbadev.exerciseengine.identity.application.port;

import com.wierzbadev.exerciseengine.training.application.adatper.UserProfileDto;

import java.util.Optional;

public interface UserProfilePort {

    Optional<UserProfileDto> getUserProfile(String keycloakId);
}
