package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSessionRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringJpaExerciseSessionRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSessionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.ExerciseSessionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
@RequiredArgsConstructor
public class JpaExerciseSessionRepository implements ExerciseSessionRepository {

    private final SpringJpaExerciseSessionRepository repository;
    private final ExerciseSessionMapper mapper;

    @Override
    public List<ExerciseSession> findLastSessions(Long exerciseId, int limit) {
        return repository
                .findTop5ByExerciseStateIdOrderByPerformedAtDesc(exerciseId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Set<Long> findDistinctExerciseIds(Long sessionId) {
        return repository.findDistinctExerciseIds(sessionId);
    }

    @Override
    public void save(ExerciseSession session) {
        ExerciseSessionEntity entity = mapper.toEntity(session);
        repository.save(entity);
    }

    @Override
    public int countDistinctExercisesInSession(Long workoutSessionId) {
        return repository.countDistinctByWorkoutSession_Id(workoutSessionId);
    }
}
