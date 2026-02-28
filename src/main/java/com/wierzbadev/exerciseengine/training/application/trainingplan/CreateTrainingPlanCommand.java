package com.wierzbadev.exerciseengine.training.application.trainingplan;

import java.util.List;

public record CreateTrainingPlanCommand(
        String name,
        String goal,
        int dayPerWeek,
        List<CreateTemplateExerciseCommand> exercises
) {
}
