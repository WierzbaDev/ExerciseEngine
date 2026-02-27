package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

public record ExerciseName(String name) {
    public ExerciseName {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Exercise name cannot be empty");
        }
    }
}
