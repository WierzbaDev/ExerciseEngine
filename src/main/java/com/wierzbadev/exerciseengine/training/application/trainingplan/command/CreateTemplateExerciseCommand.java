package com.wierzbadev.exerciseengine.training.application.trainingplan.command;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ProgressionType;

public record CreateTemplateExerciseCommand(
        Long exerciseDefinitionId,
        int dayIndex,
        int repMin,
        int repMax,
        int sets,
        ProgressionType progressionType,
        double increment
) {
}
