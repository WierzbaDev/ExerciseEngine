package com.wierzbadev.exerciseengine.analytics.application.response;

import java.util.List;

public record WorkoutSummaryResponse(
        int streak,
        List<PersonalRecordsView> records
) {
}
