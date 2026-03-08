package com.wierzbadev.exerciseengine.training.domain.session;

import java.time.LocalDateTime;
import java.util.List;

public record ExerciseSession(
        Long exerciseId,
        int orderInWorkout,
        List<ExerciseSet> sets,
        LocalDateTime performedAt
) {
//    public boolean isComfortable(double threshold) {
//        return sets.stream()
//                .allMatch(s -> s.isComfortable(threshold));
//    }

    public boolean isComfortable(double threshold) {

        double avg = sets.stream()
                .mapToDouble(s -> s.rpe().value())
                .average()
                .orElse(10);

        return avg <= threshold && !hasSafetyFailure();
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
