package com.wierzbadev.exerciseengine.model;

public record DecisionContext(
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext,
        UserProfile userProfile
) {
}
