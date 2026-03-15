package com.wierzbadev.exerciseengine.training.application.preview;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;

import java.util.List;

public record TrainingPlanPreviewResponse(
        String planName,
        ExperienceLevel level,
        int sessionsPerWeek,
        SessionDurationRange sessionDurationRange,
        int workoutsInPlan,
        List<TrainingSplitDay> trainingSplitDays,
        List<TrainingDayView> days
) {
}
