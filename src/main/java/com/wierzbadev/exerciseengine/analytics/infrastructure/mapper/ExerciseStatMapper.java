package com.wierzbadev.exerciseengine.analytics.infrastructure.mapper;

import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStat;
import com.wierzbadev.exerciseengine.analytics.infrastructure.entity.ExerciseStatEntity;
import org.springframework.stereotype.Component;

@Component
public class ExerciseStatMapper {

    public ExerciseStat toDomain(ExerciseStatEntity e) {
        return ExerciseStat.restore(
                e.getId(),
                e.getKeycloakId(),
                e.getExerciseDefinitionId(),
                e.getDate(),
                e.getWeight(),
                e.getReps(),
                e.getVolume()
        );
    }

    public ExerciseStatEntity toEntity(ExerciseStat d) {
        ExerciseStatEntity entity = new ExerciseStatEntity();

        entity.setId(d.getId());
        entity.setKeycloakId(d.getKeycloakId());
        entity.setExerciseDefinitionId(d.getExerciseDefinitionId());
        entity.setDate(d.getDate());
        entity.setWeight(d.getWeight());
        entity.setReps(d.getReps());
        entity.setVolume(d.getVolume());

        return entity;
    }
}
