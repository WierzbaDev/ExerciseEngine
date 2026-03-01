package com.wierzbadev.exerciseengine.training.application.matching;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.EquipmentType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.FatigueProfile;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;

import java.util.Set;

public record SelectBestPlanCommand(
        TrainingGoal goal,
        ExperienceLevel level,
        FatigueProfile fatigue,
        int minMinutes,
        int maxMinutes,
        int daysPerWeek,
        Set<EquipmentType> availableEquipment
) {
}
