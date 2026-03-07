package com.wierzbadev.exerciseengine.training.infrastructure.controller.userprofile.request;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record CreateProfileRequest(
        @NotNull(message = "Training goal must not be null")
        TrainingGoal goal,

        @NotNull(message = "Experience level must not be null")
        ExperienceLevel level,

        @NotNull(message = "Fatigue tolerance must not be null")
        FatigueProfile fatigueTolerance,

        @NotNull(message = "Days per week must not be null")
        int daysPerWeek,

        Set<EquipmentType> availableEquipments,

        @NotNull(message = "Session duration must not be null")
        SessionDurationRange sessionDuration
) {
}
