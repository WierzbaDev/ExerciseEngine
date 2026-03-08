package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseStateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.PlanTemplateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TrainingPlanMapper {

    private final ExerciseMapper exerciseMapper;

    public TrainingPlan toDomain(TrainingPlanEntity entity) {
        List<Exercise> exercises = entity.getExercises().stream()
                .map(exerciseMapper::toDomain)
                .collect(Collectors.toCollection(ArrayList::new));

        return new TrainingPlan(
                entity.getId(),
                entity.getKeycloakId(),
                entity.getTemplate().getId(),
                entity.getCurrentWeek(),
                entity.getBlockLength(),
                entity.getTemplate().getCycleLengthWeeks(),
                entity.getWorkoutsCompletedInWeek(),
                entity.getSessionsPerWeek(),
                exercises,
                entity.isActive()
        );
    }

    public TrainingPlanEntity toEntity(
            TrainingPlan trainingPlan,
            PlanTemplateEntity templateEntity,
            Function<Long, ExerciseDefinitionEntity> definitionProvider
    ) {

        TrainingPlanEntity entity = new TrainingPlanEntity();

        entity.setId(trainingPlan.getId());
        entity.setKeycloakId(trainingPlan.getKeycloakId());
        entity.setCurrentWeek(trainingPlan.getCurrentWeek());
        entity.setBlockLength(trainingPlan.getBlockLength());
        entity.setTemplate(templateEntity);

        entity.getExercises().clear();

        for (Exercise exercise : trainingPlan.getExercises()) {

            ExerciseDefinitionEntity definitionEntity =
                    definitionProvider.apply(exercise.getExerciseDefinitionId());

            ExerciseStateEntity exerciseEntity =
                    exerciseMapper.toEntity(exercise, entity, definitionEntity);

            entity.getExercises().add(exerciseEntity);
        }

        entity.setSessionsPerWeek(templateEntity.getSessionsPerWeek());
        entity.setWorkoutsCompletedInWeek(trainingPlan.getWorkoutsCompletedInWeek());

        entity.setActive(trainingPlan.isActive());

        return entity;
    }
}
