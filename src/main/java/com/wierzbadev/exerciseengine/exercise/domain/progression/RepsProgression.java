package com.wierzbadev.exerciseengine.exercise.domain.progression;

import com.wierzbadev.exerciseengine.exercise.domain.Exercise;

public class RepsProgression implements Progression {

    @Override
    public void increase(Exercise exercise) {
        exercise.getReps().increaseReps(exercise.getRepsIncrement());
    }
}
