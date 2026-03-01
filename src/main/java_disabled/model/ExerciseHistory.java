package com.wierzbadev.exerciseengine.model;

import java.util.List;

public record ExerciseHistory(
        Long exerciseId,
        List<ExerciseSession> lastSessions
) {
}
