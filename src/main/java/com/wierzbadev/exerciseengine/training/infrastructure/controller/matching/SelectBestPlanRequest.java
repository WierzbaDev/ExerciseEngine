package com.wierzbadev.exerciseengine.training.infrastructure.controller.matching;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.EquipmentType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.FatigueProfile;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Set;

public record SelectBestPlanRequest(
        @NotNull(message = "Training goal must not be null")
        TrainingGoal goal,

        @NotNull(message = "Experience level must not be null")
        ExperienceLevel level,

        @NotNull(message = "FatigueProfile must not be null")
        FatigueProfile fatigue,

        @NotNull(message = "Min minutes must not be null")
        @Positive
        int minMinutes,

        @NotNull(message = "Max minutes must not be null")
        @Positive
        int maxMinutes,

        @NotNull(message = "Days per week must not be null")
        @Positive
        int daysPerWeek,

        Set<EquipmentType> availableEquipment
) {
}
