package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.SessionDurationRangeEmbeddable;

public record WorkoutPreviewRow(
        String planName,
        int dayIndex,
        int exercisesCount,
        SessionDurationRangeEmbeddable sessionDurationRange,
        String name
) {
}
