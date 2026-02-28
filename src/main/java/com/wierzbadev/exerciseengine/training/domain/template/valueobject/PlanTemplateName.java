package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.template.PlanTemplateError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.template.PlanTemplateException;

public record PlanTemplateName(String value) {
    public PlanTemplateName {
        if (value == null || value.isBlank()) {
            throw new PlanTemplateException(PlanTemplateError.PLAN_TEMPLATE_NAME_NOT_BLANK);
        }
    }
}
