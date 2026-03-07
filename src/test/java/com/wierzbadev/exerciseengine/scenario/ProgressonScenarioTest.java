//package com.wierzbadev.exerciseengine.scenario;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
//import com.wierzbadev.exerciseengine.training.WorkoutEvaluation;
//import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
//import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
//import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
//import com.wierzbadev.exerciseengine.training.domain.progression.progression.*;
//import com.wierzbadev.exerciseengine.training.domain.session.*;
//import com.wierzbadev.exerciseengine.training.domain.shared.*;
//import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.*;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.test.context.ActiveProfiles;
//
//import java.io.File;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//@SpringBootTest
//@ActiveProfiles("test")
//class ProgressionScenarioTest {
//
//    @Autowired
//    WorkoutEvaluation workoutEvaluation;
//
//    private final ObjectMapper mapper =
//            new ObjectMapper(new YAMLFactory());
//
//    @Test
//    void runAllScenarios() throws Exception {
//
//        File folder =
//                new ClassPathResource("scenarios").getFile();
//
//        for (File file : folder.listFiles()) {
//
//            if (!file.isFile()) continue;
//            if (!file.getName().endsWith(".yaml")) continue;
//            if (file.length() == 0) continue;
//
//            Scenario scenario =
//                    mapper.readValue(file, Scenario.class);
//
//            executeScenario(scenario);
//        }
//    }
//
//    private void executeScenario(Scenario scenario) {
//
//        Progression progression =
//                createProgression(scenario.template().progressionType());
//
//        Exercise exercise = new Exercise(
//                null,
//                1L,
//                new Weight(scenario.initialState().load()),
//                new Reps(scenario.initialState().reps()),
//                scenario.template().sets(),
//                progression,
//                new Weight(scenario.template().increment()),
//                new Reps(1),
//                new Reps(scenario.template().repRangeMin()),
//                new Reps(scenario.template().repRangeMax())
//        );
//
//        List<ExerciseSet> sets = scenario.session().stream()
//                .map(s -> new ExerciseSet(
//                        new Weight(s.weight()),
//                        new Reps(s.reps()),
//                        new Rpe(s.rpe()),
//                        s.failed(),
//                        FailureType.NONE
//                ))
//                .toList();
//
//        ExerciseSession session =
//                new ExerciseSession(1L, 0, sets);
//
//        ExerciseHistory history =
//                new ExerciseHistory(1L, List.of());
//
//        WorkoutContext context =
//                new WorkoutContext(
//                        0,
//                        0,
//                        averageRpe(sets),
//                        new RegressionRatio(0)
//                );
//
//        TrainingPlan plan =
//                new TrainingPlan(
//                        null,
//                        "abc",
//                        1L,
//                        1,
//                        4,
//                        null,
//                        List.of(exercise)
//                );
//
//        ProgressionDecision decision =
//                workoutEvaluation.evaluate(
//                        plan,
//                        exercise,
//                        session,
//                        history,
//                        context
//                );
//
//        assertEquals(
//                ProgressionDecision.valueOf(
//                        scenario.expected().decision()
//                ),
//                decision
//        );
//
//        assertEquals(
//                scenario.expected().nextReps(),
//                exercise.getReps().getReps()
//        );
//
//        assertEquals(
//                scenario.expected().nextLoad(),
//                exercise.getLoad().getWeight(),
//                0.0001
//        );
//    }
//
//    private Rpe averageRpe(List<ExerciseSet> sets) {
//        double avg = sets.stream()
//                .mapToDouble(s -> s.rpe().value())
//                .average()
//                .orElse(0);
//
//        return new Rpe(avg);
//    }
//
//    private Progression createProgression(String type) {
//        return switch (type.toUpperCase()) {
//            case "DOUBLE" -> new DoubleProgression();
//            case "LOAD" -> new LoadProgression();
//            case "REPS" -> new RepsProgression();
//            default -> throw new IllegalArgumentException(
//                    "Unknown progression: " + type
//            );
//        };
//    }
//}