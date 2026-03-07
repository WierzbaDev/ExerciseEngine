package com.wierzbadev.exerciseengine.training.infrastructure.controller.userprofile.request;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;

import java.util.Set;

public record UpdateUserProfileRequest(
        TrainingGoal goal,
        ExperienceLevel level,
        FatigueProfile fatigueTolerance,
        Integer daysPerWeek,
        Set<EquipmentType> availableEquipments,
        SessionDurationRange sessionDuration
) {
}
