//package com.wierzbadev.exerciseengine.training.domain.rule;
//
//import com.wierzbadev.exerciseengine.training.domain.progression.rule.SafetyRule;
//import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
//import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSet;
//import com.wierzbadev.exerciseengine.training.domain.shared.FailureType;
//import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
//import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
//import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class SafetyRuleTest {
//
//    @Test
//    void shouldReturnChangeExerciseWhenSafetyFailure() {
//        ExerciseSet set = new ExerciseSet(
//                null,
//                null,
//                new Rpe(8.0),
//                true,
//                FailureType.PAIN
//        );
//
//        ExerciseSession session
//                = new ExerciseSession(1L, 1, List.of(set));
//
//        DecisionContext context = new DecisionContext(
//                session,
//                null,
//                null
//        );
//
//        SafetyRule rule = new SafetyRule();
//
//        var result = rule.evaluate(context);
//
//        assertTrue(result.isPresent());
//        assertEquals(ProgressionDecision.CHANGE_EXERCISE, result.get());
//    }
//
//}