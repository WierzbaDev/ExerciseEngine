package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseStateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TrainingPlanMapper {

    private final ExerciseMapper exerciseMapper;

    public TrainingPlan toDomain(TrainingPlanEntity entity) {
        List<Exercise> exercises = entity.getExercises().stream()
                .map(exerciseMapper::toDomain)
                .toList();

        return new TrainingPlan(
                entity.getId(),
                entity.getUserId(),
                exercises
        );
    }

    public TrainingPlanEntity toEntity(TrainingPlan trainingPlan) {
        TrainingPlanEntity entity = new TrainingPlanEntity();

        entity.setId(trainingPlan.getId());
        entity.setUserId(trainingPlan.getUserId());

        entity.getExercises().clear();

        for (Exercise exercise : trainingPlan.getExercises()) {
            ExerciseStateEntity exerciseEntity = exerciseMapper.toEntity(exercise, entity);

            entity.getExercises().add(exerciseEntity);
        }

        return entity;
    }
}
