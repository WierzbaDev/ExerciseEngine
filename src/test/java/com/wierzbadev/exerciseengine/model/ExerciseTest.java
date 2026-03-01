//package com.wierzbadev.exerciseengine.model;
//
//import org.junit.jupiter.api.Test;
//
//class ExerciseTest {
//
//    @Test
//    void shouldIncreaseLoad_whenModeIsLOAD() {
//        Exercise exercise = new Exercise(
//                "Bench press",
//                100.0,
//                5,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                3,
//                6
//        );
//
//        exercise.increase();
//
//        assertEquals(102.5, exercise.getLoad());
//        assertEquals(5, exercise.getReps());
//    }
//
//    @Test
//    void shouldIncreaseReps_whenModeIsREPS() {
//        Exercise exercise = new Exercise(
//                "Exercise 2",
//                50.0,
//                8,
//                ProgressionMode.REPS,
//                2.5,
//                2,
//                8,
//                12
//        );
//
//        exercise.increase();
//
//        assertEquals(50.0, exercise.getLoad());
//        assertEquals(10, exercise.getReps());
//    }
//
//    @Test
//    void shouldIncreaseReps_whenModeIsDOUBLE_andBelowTopRange() {
//        Exercise exercise = new Exercise(
//                "Exercise 3",
//                60.0,
//                8,
//                ProgressionMode.DOUBLE,
//                2.5,
//                2,
//                8,
//                12
//        );
//
//        exercise.increase();
//
//        assertEquals(60.0, exercise.getLoad());
//        assertEquals(10, exercise.getReps());
//    }
//
//    @Test
//    void shouldIncreaseLoadAndResetReps_whenModeIsDOUBLE_andAtTopRange() {
//        Exercise exercise = new Exercise(
//                "Exercise 4",
//                60.0,
//                12,
//                ProgressionMode.DOUBLE,
//                2.5,
//                2,
//                8,
//                12
//        );
//
//        exercise.increase();
//
//        assertEquals(62.5, exercise.getLoad());
//        assertEquals(8, exercise.getReps());
//    }
//
//    @Test
//    void shouldRegressLoadByFivePercent() {
//        Exercise exercise = new Exercise(
//                "Exercise 5",
//                100.0,
//                5,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                3,
//                6
//        );
//
//        exercise.regress();
//
//        assertEquals(95.0, exercise.getLoad());
//    }
//
//    @Test
//    void shouldRegressLoadByGivenPercent() {
//        Exercise exercise = new Exercise(
//                "Exercise 6",
//                100.0,
//                5,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                3,
//                6
//        );
//
//        exercise.regress(0.3); // 30%
//
//        assertEquals(70.0, exercise.getLoad());
//        assertEquals(5, exercise.getReps());
//    }
//
//    @Test
//    void shouldRoundLoadAfterRegression() {
//        Exercise exercise = new Exercise(
//                "Exercise 7",
//                102.5,
//                5,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                3,
//                6
//        );
//
//        exercise.regress(0.3); // 102.5 * 0.7 = 71.75 → 72.0
//
//        assertEquals(72.0, exercise.getLoad());
//    }
//}