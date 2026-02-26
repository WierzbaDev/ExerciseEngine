package com.wierzbadev.exerciseengine.exercise.application;

import com.wierzbadev.exerciseengine.exercise.WorkoutEvaluation;
import com.wierzbadev.exerciseengine.exercise.domain.*;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@RequiredArgsConstructor
public class EvaluateWorkoutUseCase {

    private final TrainingPlanRepository repository;
    private final WorkoutEvaluation workoutEvaluation;
    private final ExerciseSessionRepository sessionRepository;

    public ProgressionDecision execute(
            Long userId,
            ExerciseSession session,
            WorkoutContext workoutContext,
            UserProfile userProfile
    ) {
        TrainingPlan plan = repository.findTrainingPlanByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("No training plan found for id: " + userId));

        Exercise exercise = plan.findExercise(session.exerciseId());

        List<ExerciseSession> lastSessions =
                sessionRepository.findLastSessions(
                        session.exerciseId(),
                        5
                );

        ExerciseHistory history = new ExerciseHistory(
                session.exerciseId(),
                lastSessions
        );

        ProgressionDecision decision =
                workoutEvaluation.evaluate(
                        plan,
                        exercise,
                        session,
                        history,
                        workoutContext,
                        userProfile
                );

        repository.saveTrainingPlan(plan);

        return decision;
    }
}
