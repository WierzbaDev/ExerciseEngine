package com.wierzbadev.exerciseengine.training.domain.exceptions.exercise;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ExerciseException extends RuntimeException {
    private final ExerciseError error;
}
