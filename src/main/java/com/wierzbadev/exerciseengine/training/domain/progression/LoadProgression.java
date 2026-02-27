package com.wierzbadev.exerciseengine.training.domain.progression;

import com.wierzbadev.exerciseengine.training.domain.Exercise;

public class LoadProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        exercise.getLoad().increaseLoad(exercise.getIncrementLoad());
    }
}
