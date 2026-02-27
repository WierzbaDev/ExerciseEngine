package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.training.WorkoutEvaluation;
import com.wierzbadev.exerciseengine.training.domain.*;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.valueobject.RegressionRatio;
import com.wierzbadev.exerciseengine.training.domain.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.valueobject.Rpe;
import com.wierzbadev.exerciseengine.training.domain.valueobject.Weight;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluateWorkoutUseCase {

    private final TrainingPlanRepository repository;
    private final WorkoutEvaluation workoutEvaluation;
    private final ExerciseSessionRepository sessionRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
    public ProgressionDecision execute(
            Long userId,
            Long exerciseId,
            List<SetInput> setInputs
    ) {
        TrainingPlan plan = repository.findTrainingPlanByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("No training plan found for id: " + userId));

        Exercise exercise = plan.findExercise(exerciseId);

        ExerciseSession currentSession = buildSession(exerciseId, setInputs);

        sessionRepository.save(currentSession);

        List<ExerciseSession> history =
                sessionRepository.findLastSessions(exerciseId, 5);

        ExerciseHistory exerciseHistory = new ExerciseHistory(
                exerciseId, history);

        WorkoutContext context = buildWorkoutContext(currentSession, exerciseHistory);

        ProgressionDecision decision =
                workoutEvaluation.evaluate(
                        plan,
                        exercise,
                        currentSession,
                        exerciseHistory,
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
                .map(s -> {
                    FailureType type =
                            s.failureType() == null
                                ? FailureType.NONE
                                : FailureType.valueOf(s.failureType().toUpperCase());

                    return new ExerciseSet(
                            new Weight(s.weight()),
                            new Reps(s.reps()),
                            new Rpe(s.rpe()),
                            s.failed(),
                            type
                    );
                })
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
