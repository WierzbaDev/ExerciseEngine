package com.wierzbadev.exerciseengine.training.application.profile.command;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;

import java.util.Set;

public record UpdateUserProfile(
        TrainingGoal goal,
        ExperienceLevel level,
        FatigueProfile fatigueTolerance,
        Integer daysPerWeek,
        Set<EquipmentType> availableEquipments,
        SessionDurationRange sessionDuration
) {
}
