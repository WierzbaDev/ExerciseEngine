package com.wierzbadev.exerciseengine.exercise.domain;

public record UserProfile(
        int trainingExperienceYears,
        int age,
        int sessionsPerWeek,
        int weeksSinceDeload
) {
}
