package com.wierzbadev.exerciseengine.training.application.schedule.response;

import java.time.DayOfWeek;
import java.util.Set;

public record WorkoutScheduleDto(
        Set<DayOfWeek> days,
        int completed,
        int target
) {
}
