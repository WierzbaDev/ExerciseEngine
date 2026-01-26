package com.wierzbadev.exerciseengine.model;

public record UserProfile(
        int trainingExperienceYears,
        int age,
        int sessionsPerWeek,
        int weeksSinceDeload
) {
}
