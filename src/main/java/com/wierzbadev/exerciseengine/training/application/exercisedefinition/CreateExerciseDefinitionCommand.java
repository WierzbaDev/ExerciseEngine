package com.wierzbadev.exerciseengine.training.application.exercisedefinition;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExerciseType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.MuscleGroup;

import java.util.Set;

public record CreateExerciseDefinitionCommand(
        String name,
        MuscleGroup primaryGroup,
        Set<MuscleGroup> secondaryGroup,
        ExerciseType type
) {
}
