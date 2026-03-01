package com.wierzbadev.exerciseengine.training.domain.exceptions.progression;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProgressionException extends RuntimeException {
    private final ProgressionError error;
}
