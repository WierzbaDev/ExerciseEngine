package com.wierzbadev.exerciseengine.training.application.trainingplan;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;

import java.util.List;

public record CreateTrainingPlanCommand(
        String name,
        TrainingGoal goal,
        int dayPerWeek,
        List<CreateTemplateExerciseCommand> exercises
) {
}
