package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.training.application.workout.response.CurrentWorkoutResponse;
import com.wierzbadev.exerciseengine.training.application.workout.response.ExerciseDetails;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinition;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinitionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GetCurrentWorkoutUseCase {

    private final TrainingPlanRepository repository;
    private final ExerciseDefinitionRepository definitionRepository;

    @Transactional(readOnly = true)
    public CurrentWorkoutResponse execute(String keycloakId) {
        TrainingPlan plan = repository.findActiveByKeycloakId(keycloakId)
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));


        int nextIdx = plan.getWorkoutsCompletedInWeek();
        System.out.println("index: " + nextIdx);
        List<Exercise> exercises = plan.exercisesForDay(nextIdx);

        Set<Long> definitionIds = exercises.stream()
                .map(Exercise::getExerciseDefinitionId)
                .collect(Collectors.toSet());



        List<ExerciseDefinition> definitions =
                definitionRepository.findDefinitionsByIds(definitionIds);


        Map<Long, ExerciseDefinition> definitionMap = definitions.stream()
                .collect(Collectors.toMap(
                        ExerciseDefinition::getId,
                        d -> d
                ));

        List<ExerciseDetails> details = exercises.stream()
                .map(e -> {
                    ExerciseDefinition def = definitionMap.get(e.getExerciseDefinitionId());

                    return toDetails(e, def);
                })
                .toList();

        return new CurrentWorkoutResponse(
                plan.getId(),
                details
        );
    }

    private ExerciseDetails toDetails(Exercise exercise, ExerciseDefinition def) {
        return new ExerciseDetails(
                exercise.getId(),
                def.getName().name(),
                exercise.getSets(),
                exercise.getReps().getReps(),
                exercise.getLoad().getWeight()
        );
    }
}
