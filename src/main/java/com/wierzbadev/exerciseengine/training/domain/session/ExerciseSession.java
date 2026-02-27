package com.wierzbadev.exerciseengine.training.domain.session;

import java.util.List;

public record ExerciseSession(
        Long exerciseId,
        int orderInWorkout,
        List<ExerciseSet> sets
) {
    public boolean isComfortable(double threshold) {
        return sets.stream()
                .allMatch(s -> s.isComfortable(threshold));
    }

    public boolean hasNearMaxEffort() {
        return sets().stream()
                .anyMatch(ExerciseSet::hasNearMaxEffort);
    }

    public boolean hasSafetyFailure() {
        return sets.stream()
                .anyMatch(ExerciseSet::isSafetyFailed);
    }
}
