package com.wierzbadev.exerciseengine.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseTest {

    @Test
    void shouldIncreaseLoad_whenModeIsLOAD() {
        Exercise exercise = new Exercise(
                100.0,
                5,
                ProgressionMode.LOAD,
                2.5,
                1,
                3,
                6
        );

        exercise.increase();

        assertEquals(102.5, exercise.getLoad());
        assertEquals(5, exercise.getReps());
    }

    @Test
    void shouldIncreaseReps_whenModeIsREPS() {
        Exercise exercise = new Exercise(
                50.0,
                8,
                ProgressionMode.REPS,
                2.5,
                2,
                8,
                12
        );

        exercise.increase();

        assertEquals(50.0, exercise.getLoad());
        assertEquals(10, exercise.getReps());
    }

    @Test
    void shouldIncreaseReps_whenModeIsDOUBLE_andBelowTopRange() {
        Exercise exercise = new Exercise(
                60.0,
                8,
                ProgressionMode.DOUBLE,
                2.5,
                2,
                8,
                12
        );

        exercise.increase();

        assertEquals(60.0, exercise.getLoad());
        assertEquals(10, exercise.getReps());
    }

    @Test
    void shouldIncreaseLoadAndResetReps_whenModeIsDOUBLE_andAtTopRange() {
        Exercise exercise = new Exercise(
                60.0,
                12,
                ProgressionMode.DOUBLE,
                2.5,
                2,
                8,
                12
        );

        exercise.increase();

        assertEquals(62.5, exercise.getLoad());
        assertEquals(8, exercise.getReps());
    }

    @Test
    void shouldRegressLoadByFivePercent() {
        Exercise exercise = new Exercise(
                100.0,
                5,
                ProgressionMode.LOAD,
                2.5,
                1,
                3,
                6
        );

        exercise.regress();

        assertEquals(95.0, exercise.getLoad());
    }
}