package com.wierzbadev.exerciseengine.training.application.todayworkout;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows.PreviewExercise;

import java.util.List;

public record TodayWorkoutResponse(
        int dayIndex,
        int exercisesCount,
        SessionDurationRange sessionDurationRange,
        List<PreviewExercise> previewExercises
) {
}
