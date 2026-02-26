package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSession;
import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSessionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaExerciseSessionRepository implements ExerciseSessionRepository {
    @Override
    public List<ExerciseSession> findLastSessions(Long exerciseId, int limit) {
        return List.of();
    }
}
