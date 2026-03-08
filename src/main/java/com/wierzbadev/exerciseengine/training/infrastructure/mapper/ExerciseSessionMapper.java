package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSet;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSessionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSetEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExerciseSessionMapper {

    public ExerciseSession toDomain(ExerciseSessionEntity e) {
        List<ExerciseSet> sets = e.getSets().stream()
                .map(this::toDomainSet)
                .toList();

        return new ExerciseSession(
                e.getExerciseStateId(),
                0,
                sets,
                e.getPerformedAt()
        );
    }

    public ExerciseSessionEntity toEntity(ExerciseSession d) {
        ExerciseSessionEntity e = new ExerciseSessionEntity();
        e.setExerciseStateId(d.exerciseId());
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
