package com.wierzbadev.exerciseengine.training.infrastructure.controller.exercisedefinition;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExerciseType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.MuscleGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CreateExerciseDefinitionRequest(

        @NotBlank(message = "Name must not be blank")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100")
        String name,

        @NotNull(message = "Primary group must not be null")
        MuscleGroup primaryGroup,

        Set<MuscleGroup> secondaryGroup,

        @NotNull(message = "Exercise type must not be null")
        ExerciseType type
) {
}
