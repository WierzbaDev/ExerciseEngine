package com.wierzbadev.exerciseengine.training.domain.exceptions.reps;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RepsException extends RuntimeException {
    private final RepsError error;
}
