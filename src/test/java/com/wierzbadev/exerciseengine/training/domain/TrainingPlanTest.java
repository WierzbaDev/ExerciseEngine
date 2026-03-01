//package com.wierzbadev.exerciseengine.training.domain;
//
//import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
//import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
//import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
//import com.wierzbadev.exerciseengine.training.domain.progression.progression.DoubleProgression;
//import com.wierzbadev.exerciseengine.training.domain.progression.progression.LoadProgression;
//import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
//import com.wierzbadev.exerciseengine.training.domain.progression.progression.RepsProgression;
//import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
//import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
//import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
//import org.junit.jupiter.api.DynamicTest;
//import org.junit.jupiter.api.TestFactory;
//
//import java.util.List;
//import java.util.stream.Stream;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//class TrainingPlanTest {
//
//    @TestFactory
//    Stream<DynamicTest> increase_should_apply_correct_progression() {
//
//        record TestCase(
//                String name,
//                double initialWeight,
//                int initialReps,
//                Object progression,
//                double incrementWeight,
//                int incrementReps,
//                int minReps,
//                int maxReps,
//                double expectedWeight,
//                int expectedReps
//        ) {}
//
//        var cases = List.of(
//
//                new TestCase(
//                        "load progression increases weight",
//                        100,
//                        5,
//                        new LoadProgression(),
//                        5,
//                        1,
//                        5,
//                        8,
//                        105,
//                        5
//                ),
//
//                new TestCase(
//                        "reps progression increases reps",
//                        100,
//                        5,
//                        new RepsProgression(),
//                        5,
//                        2,
//                        5,
//                        8,
//                        100,
//                        7
//                ),
//
//                new TestCase(
//                        "reps and weight progression, increase reps",
//                        100,
//                        5,
//                        new DoubleProgression(),
//                        2.5,
//                        2,
//                        5,
//                        8,
//                        100,
//                        7
//                ),
//
//                new TestCase(
//                        "max reps progression, increase weight and reps set default",
//                        100,
//                        8,
//                        new DoubleProgression(),
//                        2.5,
//                        2,
//                        5,
//                        8,
//                        102.5,
//                        5
//                )
//        );
//
//        return cases.stream().map(tc ->
//                DynamicTest.dynamicTest(tc.name(), () -> {
//
//                    Exercise exercise = new Exercise(
//                            1L,
//                            new Weight(tc.initialWeight()),
//                            new Reps(tc.initialReps()),
//                            (Progression) tc.progression(),
//                            new Weight(tc.incrementWeight()),
//                            new Reps(tc.incrementReps()),
//                            new Reps(tc.minReps()),
//                            new Reps(tc.maxReps())
//                    );
//
//                    TrainingPlan plan = new TrainingPlan(1L, 1L, List.of(exercise));
//
//                    plan.apply(ProgressionDecision.INCREASE, exercise);
//
//                    assertEquals(tc.expectedWeight(), exercise.getLoad().getWeight());
//                    assertEquals(tc.expectedReps(), exercise.getReps().getReps());
//                })
//        );
//    }
//}