package com.wierzbadev.exerciseengine.exercise.domain.decision;

import com.wierzbadev.exerciseengine.exercise.domain.ExerciseHistory;
import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSession;
import com.wierzbadev.exerciseengine.exercise.domain.UserProfile;
import com.wierzbadev.exerciseengine.exercise.domain.WorkoutContext;

public record DecisionContext(
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext,
        UserProfile userProfile
) {
}
