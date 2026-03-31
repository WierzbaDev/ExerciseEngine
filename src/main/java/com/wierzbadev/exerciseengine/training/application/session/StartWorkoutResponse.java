package com.wierzbadev.exerciseengine.training.application.session;

public record StartWorkoutResponse(
        Long sessionId,
        boolean resumed,
        Long currentExerciseIndex
) {
}
