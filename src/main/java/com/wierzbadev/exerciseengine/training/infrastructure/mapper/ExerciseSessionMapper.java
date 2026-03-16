package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSet;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSessionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSetEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.WorkoutSessionEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ExerciseSessionMapper {

    private final EntityManager em;

    public ExerciseSession toDomain(ExerciseSessionEntity e) {
        List<ExerciseSet> sets = e.getSets().stream()
                .map(this::toDomainSet)
                .toList();

        return new ExerciseSession(
                e.getExerciseStateId(),
                e.getWorkoutSession().getId(),
                0,
                sets,
                e.getPerformedAt()
        );
    }

    public ExerciseSessionEntity toEntity(ExerciseSession d) {
        ExerciseSessionEntity e = new ExerciseSessionEntity();
        e.setExerciseStateId(d.exerciseId());

        var workoutSession = em.getReference(
                WorkoutSessionEntity.class,
                d.workoutSessionId()
        );

        e.setWorkoutSession(workoutSession);
        e.setPerformedAt(d.performedAt());

        List<ExerciseSetEntity> setEntities = d.sets().stream()
                .map(set -> toEntity(set, e))
                .toList();

        e.setSets(setEntities);

        return e;
    }

    public ExerciseSet toDomainSet(ExerciseSetEntity e) {
        return new ExerciseSet(
                new Weight(e.getWeight()),
                new Reps(e.getReps()),
                new Rpe(e.getRpe()),
                e.isFailed(),
                e.getFailureType()
        );
    }

    public ExerciseSetEntity toEntity(ExerciseSet d, ExerciseSessionEntity sessionEntity) {
        ExerciseSetEntity entity = new ExerciseSetEntity();

        entity.setWeight(d.weight().getWeight());
        entity.setReps(d.reps().getReps());
        entity.setRpe(d.rpe().value());
        entity.setFailed(d.failed());
        entity.setFailureType(d.failureType());
        entity.setSession(sessionEntity);

        return entity;
    }

}
