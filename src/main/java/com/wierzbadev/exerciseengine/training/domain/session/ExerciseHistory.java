package com.wierzbadev.exerciseengine.training.domain.session;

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

    public boolean sameLoadRepeated(int count) {
        if (lastSessions == null || lastSessions.size() < REQUIRED_SESSIONS) {
            return false;
        }

        double referenceLoad = lastSessions.get(0)
                .sets().get(0)
                .weight().getWeight();

        return lastSessions.stream()
                .limit(count)
                .allMatch(session ->
                        session.sets().get(0)
                                .weight()
                                .getWeight() == referenceLoad
                );
    }

    public boolean stagnatingReps(int count) {
        if (lastSessions == null || lastSessions.size() < count) {
            return false;
        }

        int referenceReps = lastSessions.get(0)
                .sets().get(0)
                .reps()
                .getReps();

        return lastSessions.stream()
                .limit(count)
                .allMatch(session ->
                        session.sets().get(0)
                                .reps()
                                .getReps() <= referenceReps
                );
    }
}
