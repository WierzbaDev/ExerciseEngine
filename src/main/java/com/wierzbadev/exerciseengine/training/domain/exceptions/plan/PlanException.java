package com.wierzbadev.exerciseengine.training.domain.exceptions.plan;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PlanException extends RuntimeException {
    private final PlanError error;
}
