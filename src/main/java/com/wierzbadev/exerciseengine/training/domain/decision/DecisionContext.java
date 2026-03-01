package com.wierzbadev.exerciseengine.training.domain.decision;

import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseHistory;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.shared.WorkoutContext;

public record DecisionContext(
        Exercise exercise,
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext
) {
}
