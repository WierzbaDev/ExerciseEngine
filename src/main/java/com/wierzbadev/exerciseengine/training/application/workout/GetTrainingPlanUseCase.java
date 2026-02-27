package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetTrainingPlanUseCase {

    private final TrainingPlanRepository trainingPlanRepository;

    public TrainingPlanView execute(Long userId) {
        TrainingPlan plan = trainingPlanRepository.findTrainingPlanByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException(""));

        List<ExerciseView> exercises = plan.getExercises().stream()
                .map(e -> new ExerciseView(
                        e.getId(),
                        e.getName().name(),
                        e.getLoad().getWeight(),
                        e.getReps().getReps()
                ))
                .toList();

        return new TrainingPlanView(
                plan.getId(),
                userId,
                exercises
        );
    }
}
