package com.wierzbadev.exerciseengine.training.domain.shared;

public record UserProfile(
        int trainingExperienceYears,
        int age,
        int sessionsPerWeek,
        int weeksSinceDeload
) {
}
