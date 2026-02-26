//package com.wierzbadev.exerciseengine.model;
//
//import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//class TrainingPlanDeloadTest {
//
//    @Test
//    void shouldApplyDeloadToAllExercises() {
//        Exercise squat = new Exercise(
//                "Exercise test",
//                100.0,
//                5,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                3,
//                6
//        );
//
//        Exercise bench = new Exercise(
//                "Exercise test 2",
//                80.0,
//                6,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                4,
//                8
//        );
//
//        TrainingPlan plan = new TrainingPlan(
//                List.of(squat, bench)
//        );
//
//        plan.applyDeload(0.3); // 30%
//
//        assertEquals(70.0, squat.getLoad());
//        assertEquals(56.0, bench.getLoad());
//    }
//}