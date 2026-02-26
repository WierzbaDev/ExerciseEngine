package com.wierzbadev.exerciseengine.exercise.application;

import java.util.List;

public record TrainingPlanView(
        Long id,
        Long userId,
        List<ExerciseView> exercises
) {
}
