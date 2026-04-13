package com.wierzbadev.exerciseengine.training.domain.session;

import java.util.List;
import java.util.Set;

public interface ExerciseSessionRepository {
    List<ExerciseSession> findLastSessions(
            Long exerciseId,
            int limit
    );

    Set<Long> findDistinctExerciseIds(Long sessionId);

    void save(ExerciseSession session);

    int countDistinctExercisesInSession(Long workoutSessionId);
}
