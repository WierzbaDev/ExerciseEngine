package com.wierzbadev.exerciseengine.training.domain.exceptions.weight;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WeightException extends RuntimeException {
    private final WeightError error;
}
