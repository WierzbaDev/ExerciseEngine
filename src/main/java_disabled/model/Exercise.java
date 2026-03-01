package com.wierzbadev.exerciseengine.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Exercise {
    private final String name;
    private double load;
    private int reps;
    private final ProgressionMode progressionMode;
    private final double loadIncrement;
    private final int repsIncrement;
    private final int repRangeMin;
    private final int repRangeMax;

    public void increase() {
        switch (progressionMode) {
            case LOAD -> increaseLoad();
            case REPS -> increaseReps();
            case DOUBLE -> doubleProgression();
        }
    }

    public void regress() {
        load = round(load * 0.95);
    }

    public void regress(double percent) {
        load = round(load * (1.0 - percent));
    }

    private void increaseLoad() {
        load = round(load + loadIncrement);
    }

    private void increaseReps() {
        reps += repsIncrement;
    }

    private void doubleProgression() {
        if (reps >= repRangeMax) {
            increaseLoad();
            reps = repRangeMin;
        } else {
            increaseReps();
        }
    }

    private double round(double value) {
        return Math.round(value * 2.0) / 2.0;
    }
}
