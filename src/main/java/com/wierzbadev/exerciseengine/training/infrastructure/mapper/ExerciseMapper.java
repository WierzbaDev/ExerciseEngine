package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseStateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExerciseMapper {

    private final ProgressionMapper mapper;

    public Exercise toDomain(ExerciseStateEntity e) {
        return new Exercise(
                e.getId(),
                e.getExerciseDefinition().getId(),
                new Weight(e.getCurrentLoad()),
                new Reps(e.getCurrentReps()),
                e.getSets(),
                mapper.toDomain(e.getProgressionType()),
                new Weight(e.getIncrementWeight()),
                new Reps(e.getRepsIncrement()),
                new Reps(e.getRepRangeMin()),
                new Reps(e.getRepRangeMax())
        );
    }

    public ExerciseStateEntity toEntity(
            Exercise e,
            TrainingPlanEntity parent,
            ExerciseDefinitionEntity definitionEntity
    ) {

        ExerciseStateEntity entity = new ExerciseStateEntity();

        entity.setId(e.getId());
        entity.setExerciseDefinition(definitionEntity);
        entity.setSets(e.getSets());
        entity.setCurrentLoad(e.getLoad().getWeight());
        entity.setCurrentReps(e.getReps().getReps());
        entity.setIncrementWeight(e.getIncrementLoad().getWeight());
        entity.setRepsIncrement(e.getRepsIncrement().getReps());
        entity.setRepRangeMin(e.getRepRangeMin().getReps());
        entity.setRepRangeMax(e.getRepRangeMax().getReps());
        entity.setProgressionType(
                mapper.progressionToString(e.getProgression())
        );
        entity.setTrainingPlan(parent);

        return entity;
    }
}
