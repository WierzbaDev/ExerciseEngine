package com.wierzbadev.exerciseengine.training.domain.progression.progression;

import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;

public class LoadProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        exercise.getLoad().increaseLoad(exercise.getIncrementLoad());
    }
}
