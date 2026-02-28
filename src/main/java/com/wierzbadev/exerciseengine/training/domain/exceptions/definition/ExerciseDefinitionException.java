package com.wierzbadev.exerciseengine.training.domain.exceptions.definition;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ExerciseDefinitionException extends RuntimeException {
    private final ExerciseDefinitionError error;
}
