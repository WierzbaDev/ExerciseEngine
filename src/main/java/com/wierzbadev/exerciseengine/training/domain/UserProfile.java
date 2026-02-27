package com.wierzbadev.exerciseengine.training.domain;

public record UserProfile(
        int trainingExperienceYears,
        int age,
        int sessionsPerWeek,
        int weeksSinceDeload
) {
}
