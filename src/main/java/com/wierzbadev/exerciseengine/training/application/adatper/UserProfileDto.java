package com.wierzbadev.exerciseengine.training.application.adatper;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;

public record UserProfileDto(
        TrainingGoal goal,
        ExperienceLevel level,
        int sessionsPerWeek,
        SessionDurationRange sessionDuration
) {
}
