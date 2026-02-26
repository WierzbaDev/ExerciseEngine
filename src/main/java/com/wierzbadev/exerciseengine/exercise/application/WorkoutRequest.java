package com.wierzbadev.exerciseengine.exercise.application;

import java.util.List;

public record WorkoutRequest(
        Long userId,
        Long exerciseId,
        List<SetInput> setInputs
) {
}
