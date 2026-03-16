package com.wierzbadev.exerciseengine.training.application.preview;

import java.util.List;

public record TrainingDayView(
        int dayIndex,
        String name,
        List<TrainingExerciseView> exercises
) {
}
