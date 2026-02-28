package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

public record PlanTemplateName(String value) {
    public PlanTemplateName {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException();
        }
    }
}
