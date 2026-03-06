package com.wierzbadev.exerciseengine.training.domain.profile;

import java.util.Optional;

public interface UserProfileRepository {
    void save(UserProfile userProfile);
    Optional<UserProfile> findByKeycloakId(String keycloakId);
    boolean existsByKeycloakId(String keycloakId);
}
