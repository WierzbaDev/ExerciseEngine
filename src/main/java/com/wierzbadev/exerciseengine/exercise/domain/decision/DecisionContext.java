package com.wierzbadev.exerciseengine.exercise.domain.decision;

import com.wierzbadev.exerciseengine.exercise.domain.Exercise;
import com.wierzbadev.exerciseengine.exercise.domain.ExerciseHistory;
import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSession;
import com.wierzbadev.exerciseengine.exercise.domain.WorkoutContext;

public record DecisionContext(
        Exercise exercise,
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext
) {
}
