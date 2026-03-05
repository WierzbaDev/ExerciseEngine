package com.wierzbadev.exerciseengine.analytics.application;

import java.time.LocalDate;

public record ExerciseProgressionDto(
        Long exerciseId,
        LocalDate date,
        double weight
) {
}
