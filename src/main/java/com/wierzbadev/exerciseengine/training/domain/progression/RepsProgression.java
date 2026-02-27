package com.wierzbadev.exerciseengine.training.domain.progression;

import com.wierzbadev.exerciseengine.training.domain.Exercise;

public class RepsProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        exercise.getReps().increaseReps(exercise.getRepsIncrement());
    }
}
