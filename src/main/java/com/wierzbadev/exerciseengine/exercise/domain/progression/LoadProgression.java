package com.wierzbadev.exerciseengine.exercise.domain.progression;

import com.wierzbadev.exerciseengine.exercise.domain.Exercise;

public class LoadProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        exercise.getLoad().increaseLoad(exercise.getIncrementLoad());
    }
}
