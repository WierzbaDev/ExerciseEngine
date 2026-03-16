package com.wierzbadev.exerciseengine.training.application.workout.response;

import java.util.List;

public record CurrentWorkoutResponse(
        Long planId,
        List<ExerciseDetails> exercises
) {
}
