package com.wierzbadev.exerciseengine.exercise.application;

import com.wierzbadev.exerciseengine.exercise.WorkoutEvaluation;
import com.wierzbadev.exerciseengine.exercise.domain.*;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.RegressionRatio;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Reps;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Rpe;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Weight;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluateWorkoutUseCase {

    private final TrainingPlanRepository repository;
    private final WorkoutEvaluation workoutEvaluation;
    private final ExerciseSessionRepository sessionRepository;

    public ProgressionDecision execute(
            Long userId,
            Long exerciseId,
            List<SetInput> setInputs
    ) {
        TrainingPlan plan = repository.findTrainingPlanByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("No training plan found for id: " + userId));

        Exercise exercise = plan.findExercise(exerciseId);

        ExerciseSession currentSession = buildSession(exerciseId, setInputs);

        List<ExerciseSession> lastSessions =
                sessionRepository.findLastSessions(exerciseId, 5);

        ExerciseHistory history = new ExerciseHistory(
                exerciseId, lastSessions);

        WorkoutContext context = buildWorkoutContext(currentSession, history);

        ProgressionDecision decision =
                workoutEvaluation.evaluate(
                        plan,
                        exercise,
                        currentSession,
                        history,
                        context
                );

        repository.saveTrainingPlan(plan);

        return decision;
    }

    private ExerciseSession buildSession(
            Long exerciseId,
            List<SetInput> inputs
    ) {
        List<ExerciseSet> sets = inputs.stream()
                .map(s -> new ExerciseSet(
                        new Weight(s.weight()),
                        new Reps(s.reps()),
                        new Rpe(s.rpe()),
                        s.failed(),
                        FailureType.valueOf(s.failureType()) //FIXME NPE
                ))
                .toList();

        return new ExerciseSession(
                exerciseId,
                0,
                sets
        );
    }

    private WorkoutContext buildWorkoutContext(
            ExerciseSession session,
            ExerciseHistory history
    ) {
        double avgRpe = session.sets().stream()
                .mapToDouble(s -> s.rpe().value())
                .average()
                .orElse(0);

        double regressionRatio = calculateRegressionRatio(history);

        return new WorkoutContext(
                0,
                0,
                new Rpe(avgRpe),
                new RegressionRatio(regressionRatio)
        );
    }

    private double calculateRegressionRatio(ExerciseHistory history) {
        if (history.lastSessions().isEmpty()) {
            return 0;
        }

        long regressionCount = history.lastSessions().stream()
                .filter(ExerciseSession::hasNearMaxEffort)
                .count();

        return (double) regressionCount / history.lastSessions().size();
    }
}
