package com.wierzbadev.exerciseengine.training.domain.exceptions.template;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PlanTemplateException extends RuntimeException {

    private final PlanTemplateError error;
}
