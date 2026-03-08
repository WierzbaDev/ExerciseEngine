package com.wierzbadev.exerciseengine.training.domain.session;

import java.time.LocalDateTime;
import java.util.List;

public interface ExerciseSessionRepository {
    List<ExerciseSession> findLastSessions(
            Long exerciseId,
            int limit
    );

    void save(ExerciseSession session);

    int countTodaySessions(String keycloakId, Long planId, LocalDateTime start, LocalDateTime end);
}
