package com.wierzbadev.exerciseengine.training.application.preview;

public record TrainingExerciseView(
        Long definitionId,
        String name,
        int sets,
        int repMin,
        int repMax
) {
}
