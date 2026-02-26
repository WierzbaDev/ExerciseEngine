package com.wierzbadev.exerciseengine.exercise.domain;

import java.util.List;

public record ExerciseHistory(
        Long exerciseId,
        List<ExerciseSession> lastSessions
) {
    private static final int REQUIRED_SESSIONS = 2;

    public boolean hasRepeatedHighFatigue() {
        if (lastSessions == null || lastSessions.size() < REQUIRED_SESSIONS) {
            return false;
        }

        return lastSessions.stream()
                .limit(REQUIRED_SESSIONS)
                .allMatch(ExerciseSession::hasNearMaxEffort);
    }
}
