package com.wierzbadev.exerciseengine.training.domain.progression.progression;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ProgressionType;

public class ProgressionFactory {

    public static Progression create(ProgressionType type) {
        return switch (type) {
            case REPS ->  new RepsProgression();
            case LOAD ->  new LoadProgression();
            default -> new DoubleProgression();
        };
    }
}
