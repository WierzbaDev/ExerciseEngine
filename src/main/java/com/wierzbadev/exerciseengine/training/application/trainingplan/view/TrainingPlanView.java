package com.wierzbadev.exerciseengine.training.application.trainingplan.view;

import java.util.List;

public record TrainingPlanView(
        Long planId,
        String keycloakId,
        int currentWeek,
        int blockLength,
        int sessionsPerWeek,
        List<ExerciseView> exercises
) {
}
