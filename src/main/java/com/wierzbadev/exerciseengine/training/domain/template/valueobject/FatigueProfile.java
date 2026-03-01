package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum FatigueProfile {

    LOW(1),
    MODERATE(2),
    HIGH(3);

    private final int intensity;

    public boolean canHandle(FatigueProfile plan) {
        return this.intensity >= plan.intensity;
    }
}
