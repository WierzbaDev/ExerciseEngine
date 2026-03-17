package com.wierzbadev.exerciseengine.analytics.application.response;

public record PersonalRecordsView(
        String name,
        Long definitionId,
        Double weight
) {
}
