package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetCurrentWorkoutUseCase {

    private final TrainingPlanRepository repository;

    public List<ExerciseView> execute(String keycloakId) {
        TrainingPlan plan = repository.findActiveByKeycloakId(keycloakId)
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));


        int nextIdx = plan.getWorkoutsCompletedInWeek();
        System.out.println("index: " + nextIdx);
        List<Exercise> exercises = plan.exercisesForDay(nextIdx);

        exercises.forEach(exercise -> System.out.println("day idx: " + exercise.getDayIndex() + " exercise id: " + exercise.getId()));

        return exercises.stream().map(
                e -> new ExerciseView(
                        e.getId(),
                        ""+ e.getDayIndex(),
                        e.getLoad().getWeight(),
                        e.getReps().getReps()
                )
        ).toList();
    }
}
