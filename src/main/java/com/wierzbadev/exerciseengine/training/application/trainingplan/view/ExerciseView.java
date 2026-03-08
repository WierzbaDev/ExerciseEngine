package com.wierzbadev.exerciseengine.training.application.trainingplan.view;

public record ExerciseView(
        Long id,
        String name,
        double currentLoad,
        int currentReps,
        int sets,
        int dayIndex
) {
}