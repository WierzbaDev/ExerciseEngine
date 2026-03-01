package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseException;

public record ExerciseName(String name) {
    public ExerciseName {
        if (name.isBlank()) {
            throw new ExerciseException(ExerciseError.EXERCISE_NAME_NOT_BLANK);
        }
    }
}
