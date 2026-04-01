package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.billing.application.entitlement.port.EntitlementQuery;
import com.wierzbadev.exerciseengine.common.shared.events.ExerciseSessionCompletedEvent;
import com.wierzbadev.exerciseengine.common.shared.events.WorkoutCompletedEvent;
import com.wierzbadev.exerciseengine.training.WorkoutEvaluation;
import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanUseCase;
import com.wierzbadev.exerciseengine.training.application.workout.response.DecisionResponse;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionException;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.session.*;
import com.wierzbadev.exerciseengine.training.domain.shared.FailureType;
import com.wierzbadev.exerciseengine.training.domain.shared.WorkoutContext;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.RegressionRatio;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EvaluateWorkoutUseCase {

    private final TrainingPlanRepository repository;
    private final WorkoutEvaluation workoutEvaluation;
    private final ExerciseSessionRepository sessionRepository;
    private final SelectBestPlanUseCase selectNextPlan;
    private final ApplicationEventPublisher eventPublisher;
    private final EntitlementQuery entitlementQuery;
    private final WorkoutSessionRepository workoutSessionRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public DecisionResponse execute(
            String keycloakId,
            Long exerciseId,
            List<SetInput> setInputs
    ) {

        // ===== validate subscription
        long subStart = System.currentTimeMillis();
        if (!entitlementQuery.canWorkout(keycloakId)) {
            log.warn("User trying to use premium feature on basic account: {}", keycloakId);
            throw new PlanException(PlanError.PREMIUM_REQUIRED_SUBSCRIPTION);
        }

        log.info("entitlementQuery.canWorkout took: {}", System.currentTimeMillis() - subStart);

        long startSession = System.currentTimeMillis();
        WorkoutSession session = workoutSessionRepository.findActiveSessionByKeycloakId(keycloakId)
                .orElseThrow(() -> new SessionException(SessionError.SESSION_NOT_STARTED));
        log.info("session took: {}", System.currentTimeMillis() - startSession);

        // ===== find plan
        long planStart = System.currentTimeMillis();
        TrainingPlan plan = repository.findTrainingPlanByUserId(keycloakId)
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));
        log.info("plan took: {}", System.currentTimeMillis() - planStart);

        // ===== find exercise
        long findExerciseStart = System.currentTimeMillis();
        Exercise exercise = plan.findExercise(exerciseId);
        log.info("Find exercise took: {}", System.currentTimeMillis() - findExerciseStart);

        // ===== build exercise session
        long buildSessionStart = System.currentTimeMillis();
        ExerciseSession currentSession = buildSession(exerciseId, session.getId().id(), setInputs);
        log.info("buildSession took: {}", System.currentTimeMillis() - buildSessionStart);

        sessionRepository.save(currentSession);


        // ===== check workout completion

        int totalExercises = plan.exercisesForDay(
                exercise.getDayIndex()
        ).size();

//        LocalDateTime start = LocalDate.now().atStartOfDay();
//        LocalDateTime end = start.plusDays(1);


        long countDistinctStart = System.currentTimeMillis();
        int doneExercises = sessionRepository.countDistinctExercisesInSession(session.getId().id());
        log.info("countDistinctExercisesInSession took: {}", System.currentTimeMillis() - countDistinctStart);

//        // start workout
//        if (doneExercises == 1) {
//            log.info("Started workout: {} for user: {}", plan.getId(), keycloakId);
//        }

        // finished workout
        if (doneExercises >= totalExercises) {
            // completed
            log.info("Finished workout: {} for user: {}", plan.getId(), keycloakId);
            long completeSession = System.currentTimeMillis();
            session.completeSession();

            plan.workoutCompleted();
            workoutSessionRepository.save(session);

            eventPublisher.publishEvent(new WorkoutCompletedEvent(keycloakId));
            log.info("Complete session took: {}", System.currentTimeMillis() - completeSession);
        }

        // publish completed session event
        long publishCompleteStart = System.currentTimeMillis();
        publishSessionCompleteEvent(keycloakId, exercise.getExerciseDefinitionId(), currentSession);
        log.info("Session publish took: {}", System.currentTimeMillis() - publishCompleteStart);

        long historyStart = System.currentTimeMillis();
        List<ExerciseSession> history =
                sessionRepository.findLastSessions(exerciseId, 5);
        log.info("history took: {}", System.currentTimeMillis() - historyStart);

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

        if (plan.isCompletedPlan()) {
            log.info("Completed plan {} for user {}", plan.getId(), keycloakId);
            selectNextPlan.execute(keycloakId);
        }

        return new DecisionResponse(
                exerciseId,
                decision
        );
    }

    private ExerciseSession buildSession(
            Long exerciseId,
            Long workoutSessionId,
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
                workoutSessionId,
                0,
                sets,
                LocalDateTime.now()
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

    private void publishSessionCompleteEvent(String keycloakId, Long exerciseDefinitionId, ExerciseSession currentSession) {

        List<ExerciseSessionCompletedEvent.SetData> setData = currentSession.sets().stream()
                        .map(c -> new ExerciseSessionCompletedEvent.SetData(
                           c.weight().getWeight(),
                           c.reps().getReps(),
                           c.rpe().value(),
                           c.failed()
                        )).toList();


        eventPublisher.publishEvent(new ExerciseSessionCompletedEvent(
                keycloakId,
                exerciseDefinitionId,
                LocalDateTime.now(),
                setData
        ));
    }
}
