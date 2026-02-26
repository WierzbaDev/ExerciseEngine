package com.wierzbadev.exerciseengine.exercise.domain.progression;

import com.wierzbadev.exerciseengine.exercise.domain.Exercise;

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
