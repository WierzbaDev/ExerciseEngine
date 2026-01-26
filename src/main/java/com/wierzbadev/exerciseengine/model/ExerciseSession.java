package com.wierzbadev.exerciseengine.model;

import java.util.List;

public record ExerciseSession(
        Long exerciseId,
        int orderInWorkout,
        List<ExerciseSet> sets
) {
}
