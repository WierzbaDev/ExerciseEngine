package com.wierzbadev.exerciseengine.exercise.domain;

import java.util.List;

public interface ExerciseSessionRepository {
    List<ExerciseSession> findLastSessions(
            Long exerciseId,
            int limit
    );

    void save(ExerciseSession session);
}
