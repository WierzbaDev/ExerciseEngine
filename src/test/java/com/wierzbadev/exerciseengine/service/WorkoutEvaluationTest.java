//package com.wierzbadev.exerciseengine.service;
//
//import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
//import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
//import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//class WorkoutEvaluationTest {
//
//    @Test
//    void shouldApplyIncreaseWhenEngineReturnsIncrease() {
//        ProgressionEngine engine = Mockito.mock(ProgressionEngine.class);
//
//        Mockito.when(engine.decide(Mockito.any()))
//                .thenReturn(new DecisionResult(
//                        ProgressionDecision.DELOAD,
//                        "DeloadRule",
//                        "Global fatigue detected"
//                ));
//
//        ProgressionApplier increaseApplier = new ProgressionApplier() {
//            @Override
//            public boolean supports(ProgressionDecision decision) {
//                return decision == ProgressionDecision.INCREASE;
//            }
//
//            @Override
//            public TrainingPlan apply(TrainingPlan plan, Exercise exercise) {
//                plan.applyIncrease(exercise);
//                return plan;
//            }
//        };
//
//        WorkoutEvaluation evaluation = new WorkoutEvaluation(
//                engine,
//                List.of(increaseApplier)
//        );
//
//        Exercise exercise = new Exercise(
//                "Squat",
//                100.0,
//                5,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                3,
//                6
//        );
//
//        TrainingPlan plan = new TrainingPlan(List.of(exercise));
//
//        // WHEN
//        evaluation.evaluateExercise(dummyContext(), plan, exercise);
//
//        // THEN
//        assertEquals(102.5, exercise.getLoad());
//        assertEquals(5, exercise.getReps());
//    }
//
//    @Test
//    void shouldApplyDeloadWhenEngineReturnsDeload() {
//        // GIVEN – engine zwraca DELOAD
//        ProgressionEngine engine = Mockito.mock(ProgressionEngine.class);
//
//        Mockito.when(engine.decide(Mockito.any()))
//                .thenReturn(new DecisionResult(
//                        ProgressionDecision.DELOAD,
//                        "DeloadRule",
//                        "Global fatigue detected"
//                ));
//
//        ProgressionApplier deloadApplier = new ProgressionApplier() {
//            @Override
//            public boolean supports(ProgressionDecision decision) {
//                return decision == ProgressionDecision.DELOAD;
//            }
//
//            @Override
//            public TrainingPlan apply(TrainingPlan plan, Exercise exercise) {
//                plan.applyDeload(0.3);
//                return plan;
//            }
//        };
//
//        WorkoutEvaluation evaluation = new WorkoutEvaluation(
//                engine,
//                List.of(deloadApplier)
//        );
//
//        Exercise squat = new Exercise(
//                "Squat",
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
//                "Bench Press",
//                80.0,
//                6,
//                ProgressionMode.LOAD,
//                2.5,
//                1,
//                4,
//                8
//        );
//
//        TrainingPlan plan = new TrainingPlan(List.of(squat, bench));
//
//        // WHEN
//        evaluation.evaluateExercise(dummyContext(), plan, squat);
//
//        // THEN
//        assertEquals(70.0, squat.getLoad());
//        assertEquals(56.0, bench.getLoad());
//    }
//
//    private DecisionContext dummyContext() {
//        return new DecisionContext(
//                null,
//                null,
//                null,
//                null
//        );
//    }
//}