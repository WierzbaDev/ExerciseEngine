package com.wierzbadev.exerciseengine.training.domain.session;

import java.util.List;

public interface ExerciseSessionRepository {
    List<ExerciseSession> findLastSessions(
            Long exerciseId,
            int limit
    );

    void save(ExerciseSession session);

    int countDistinctExercisesInSession(Long workoutSessionId);
}
