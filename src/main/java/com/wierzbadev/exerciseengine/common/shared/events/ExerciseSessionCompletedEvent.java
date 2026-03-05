package com.wierzbadev.exerciseengine.common.shared.events;

import java.time.LocalDateTime;
import java.util.List;

public record ExerciseSessionCompletedEvent(
        String keycloakId,
        Long exerciseDefinitionId,
        LocalDateTime performedAt,
        List<SetData> sets
) {
    public record SetData(
            double weight,
            int reps,
            double rpe,
            boolean failed
    ) {}
}
