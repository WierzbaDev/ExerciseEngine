package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSession;
import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSessionRepository;
import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.ExerciseSessionEntity;
import com.wierzbadev.exerciseengine.exercise.infrastructure.mapper.ExerciseSessionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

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
    public void save(ExerciseSession session) {
        ExerciseSessionEntity entity = mapper.toEntity(session);
        repository.save(entity);
    }
}
