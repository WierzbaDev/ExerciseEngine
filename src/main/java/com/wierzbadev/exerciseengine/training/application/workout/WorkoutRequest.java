package com.wierzbadev.exerciseengine.training.application.workout;

import java.util.List;

public record WorkoutRequest(
        Long exerciseId,
        List<SetInput> setInputs
) {
}
