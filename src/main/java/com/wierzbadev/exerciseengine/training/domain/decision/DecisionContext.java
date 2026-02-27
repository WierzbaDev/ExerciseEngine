package com.wierzbadev.exerciseengine.training.domain.decision;

import com.wierzbadev.exerciseengine.training.domain.Exercise;
import com.wierzbadev.exerciseengine.training.domain.ExerciseHistory;
import com.wierzbadev.exerciseengine.training.domain.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.WorkoutContext;

public record DecisionContext(
        Exercise exercise,
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext
) {
}
