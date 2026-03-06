package com.wierzbadev.exerciseengine.training.application.profile.command;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;

import java.util.Set;

public record CreateProfileCommand(
        TrainingGoal goal,
        ExperienceLevel level,
        FatigueProfile fatigueTolerance,
        int daysPerWeek,
        Set<EquipmentType> availableEquipments,
        SessionDurationRange sessionDuration
) {
}
