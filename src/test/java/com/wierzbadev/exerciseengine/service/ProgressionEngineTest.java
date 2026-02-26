//package com.wierzbadev.exerciseengine.service;
//
//import com.wierzbadev.exerciseengine.exercise.domain.*;
//import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
//import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionRule;
//import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
//import com.wierzbadev.exerciseengine.service.decision.SafetyRule;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//class ProgressionEngineTest {
//
//    @Test
//    void shouldReturnDecisionFromFirstMatchingRule() {
//        DecisionRule firstRule = new DecisionRule() {
//            @Override
//            public boolean matches(DecisionContext ctx) {
//                return true;
//            }
//
//            @Override
//            public ProgressionDecision decide(DecisionContext ctx) {
//                return ProgressionDecision.CHANGE_EXERCISE;
//            }
//        };
//
//        DecisionRule secondRule = new DecisionRule() {
//            @Override
//            public boolean matches(DecisionContext ctx) {
//                return true;
//            }
//
//            @Override
//            public ProgressionDecision decide(DecisionContext ctx) {
//                return ProgressionDecision.INCREASE;
//            }
//        };
//
//        ProgressionEngine engine = new ProgressionEngine(
//                List.of(firstRule, secondRule)
//        );
//
//        DecisionResult decision = engine.decide(dummyContext());
//
//        assertEquals(ProgressionDecision.CHANGE_EXERCISE, decision.decision());
//    }
//
//    @Test
//    void shouldReturnMaintainWhenNoRuleMatches() {
//        DecisionRule rule = new DecisionRule() {
//            @Override
//            public boolean matches(DecisionContext ctx) {
//                return false;
//            }
//
//            @Override
//            public ProgressionDecision decide(DecisionContext ctx) {
//                return ProgressionDecision.INCREASE;
//            }
//        };
//
//        ProgressionEngine engine = new ProgressionEngine(List.of(rule));
//
//        DecisionResult decision = engine.decide(dummyContext());
//
//        assertEquals(ProgressionDecision.MAINTAIN, decision.decision());
//    }
//
//    @Test
//    void shouldReturnChangeExercise_whenSafetyRuleMatches() {
//        Long startTime = System.currentTimeMillis();
//        ExerciseSet failedSet = new ExerciseSet(
//                100,
//                5,
//                10,
//                true,
//                FailureType.PAIN
//        );
//
//        ExerciseSession session = new ExerciseSession(
//                1L,
//                1,
//                List.of(failedSet)
//        );
//
//        DecisionContext ctx = new DecisionContext(
//                session,
//                new ExerciseHistory(1L,List.of()),
//                new WorkoutContext(1, 4, 9.0, 0.0),
//                new UserProfile(3, 30, 3, 6)
//        );
//
//        ProgressionEngine engine = new ProgressionEngine(
//                List.of(new SafetyRule())
//        );
//
//        DecisionResult decision = engine.decide(ctx);
//        Long endTime = System.currentTimeMillis();
//        System.out.println("Execution time: " + (endTime - startTime) + " ms");
//
//        assertEquals(ProgressionDecision.CHANGE_EXERCISE, decision.decision());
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