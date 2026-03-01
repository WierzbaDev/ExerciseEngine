package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum SplitType {

    FULL_BODY(3,4),
    UPPER_LOWER(4,5),
    PUSH_PULL_LEGS(5,6),
    BRO_SPLIT(4,6);

    private final int recommendedMinDays;
    private final int recommendedMaxDays;

    public boolean supports(int daysPerWeek) {
        return daysPerWeek >= recommendedMinDays
                && daysPerWeek <= recommendedMaxDays;
    }
}
