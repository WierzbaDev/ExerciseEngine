package com.wierzbadev.exerciseengine.exercise.infrastructure.mapper;

import com.wierzbadev.exerciseengine.exercise.domain.Exercise;
import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.TrainingPlanEntity;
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
                exercises
        );
    }

    public TrainingPlanEntity toEntity(TrainingPlan trainingPlan) {
        return new TrainingPlanEntity(
                trainingPlan.getId(),
                trainingPlan.getExercises()
        );
    }
}
