package com.wierzbadev.exerciseengine.training.domain.exceptions.schedule;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ScheduleException extends RuntimeException {
    private final ScheduleError error;
}
