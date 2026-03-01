package com.wierzbadev.exerciseengine.training.domain.progression.progression;

import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;

public class RepsProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        exercise.getReps().increaseReps(exercise.getRepsIncrement());
    }
}
