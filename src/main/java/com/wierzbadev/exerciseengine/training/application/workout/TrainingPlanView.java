package com.wierzbadev.exerciseengine.training.application.workout;

import java.util.List;

public record TrainingPlanView(
        Long id,
        Long userId,
        List<ExerciseView> exercises
) {
}
