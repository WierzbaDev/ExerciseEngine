package com.wierzbadev.exerciseengine.training.domain.exceptions.regression;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RegressionException extends RuntimeException {
    private final RegressionError error;
}
