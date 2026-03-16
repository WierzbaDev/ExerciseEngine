package com.wierzbadev.exerciseengine.training.application.trainingplan.command;

import java.util.List;

public record CreateTemplateWorkoutDay(
        String name,
        int dayIndex,
        List<CreateTemplateExerciseCommand> exercises
) {
}
