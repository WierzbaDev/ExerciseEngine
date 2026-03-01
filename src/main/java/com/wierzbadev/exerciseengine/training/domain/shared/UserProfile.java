package com.wierzbadev.exerciseengine.training.domain.shared;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;

import java.util.Set;

public record UserProfile(
        TrainingGoal goal,
        ExperienceLevel level,
        FatigueProfile fatigueTolerance,
        int daysPerWeek,
        Set<EquipmentType> availableEquipments,
        SessionDurationRange sessionDuration
) {
}
