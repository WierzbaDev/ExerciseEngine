package com.wierzbadev.exerciseengine.exercise.domain.valueobject;

public record ExerciseName(String name) {
    public ExerciseName {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Exercise name cannot be empty");
        }
    }
}
