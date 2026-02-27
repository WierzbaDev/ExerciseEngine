package com.wierzbadev.exerciseengine.training.domain.progression;

import com.wierzbadev.exerciseengine.training.domain.Exercise;

public class DoubleProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        if (exercise.getReps().isGreaterOrEqual(exercise.getRepRangeMax())) {
            exercise.getLoad().increaseLoad(exercise.getIncrementLoad());
            exercise.getReps().setMinReps(exercise.getRepRangeMin());
        } else {
            exercise.getReps().increaseReps(exercise.getRepsIncrement());
        }
    }
}
