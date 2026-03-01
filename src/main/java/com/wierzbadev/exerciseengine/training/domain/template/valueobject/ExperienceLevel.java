package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ExperienceLevel {

    BEGINNER(1),
    INTERMEDIATE(2),
    ADVANCED(3);

    private final int rank;

    public int rank() {
        return rank;
    }

    public boolean isCloseTo(ExperienceLevel other) {
        return Math.abs(this.rank - other.rank) == 1;
    }
}
