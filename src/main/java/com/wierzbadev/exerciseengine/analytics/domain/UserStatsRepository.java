package com.wierzbadev.exerciseengine.analytics.domain;

import java.util.Optional;

public interface UserStatsRepository {
    void save(UserStats stats);
    Optional<UserStats> findByKeycloakId(String keycloakId);
}
