package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.billing.application.entitlement.port.EntitlementQuery;
import com.wierzbadev.exerciseengine.common.shared.events.ExerciseSessionCompletedEvent;
import com.wierzbadev.exerciseengine.training.WorkoutEvaluation;
import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanUseCase;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseHistory;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSet;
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

import java.time.LocalDate;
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
    //private final WorkoutSessionRepository workoutSessionRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRES_NEW)
    public ProgressionDecision execute(
            String keycloakId,
            Long exerciseId,
            List<SetInput> setInputs
    ) {

        // ===== validate subscription
        if (!entitlementQuery.canWorkout(keycloakId)) {
            log.warn("User trying to use premium feature on basic account: {}", keycloakId);
            throw new PlanException(PlanError.PREMIUM_REQUIRED_SUBSCRIPTION);
        }

        // ===== find plan
        TrainingPlan plan = repository.findTrainingPlanByUserId(keycloakId)
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));

//        WorkoutSession workoutSession = workoutSessionRepository.findActiveByUserId(keycloakId)
//                .orElseGet(WorkoutSession.start(
//                        keycloakId,
//                        plan.getExercises().
//                ));

        Exercise exercise = plan.findExercise(exerciseId); // FIXME issue after change next plan

        ExerciseSession currentSession = buildSession(exerciseId, setInputs);

        sessionRepository.save(currentSession);


        // ===== count today sessions

        int totalExercises = plan.exercisesForDay(
                exercise.getDayIndex()
        ).size();

        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = start.plusDays(1);
        int doneExercises = sessionRepository.countTodaySessions(keycloakId, plan.getId(), start, end);

        // start workout
        if (doneExercises == 1) {
            // start workout
            System.out.println("====== STARTED EXERCISE");
            log.info("Started workout: {} for user: {}", plan.getId(), keycloakId);
        }

        System.out.println("+++++ LOG " + doneExercises);

        // finished workout
        if (doneExercises == totalExercises) {
            // completed
            System.out.println("====== FINISHED WORKOUT");

            log.info("Finished workout: {} for user: {}", plan.getId(), keycloakId);

            plan.workoutCompleted();
        }

        // publish completed session event
        publishSessionCompleteEvent(keycloakId, exerciseId, currentSession);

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

        /*TODO if (plan.isCompletedPlan()) {
            selectNextPlan.execute(userId, null);
        }*/

        if (plan.isCompletedPlan()) {
            log.info("Completed plan {} for user {}", plan.getId(), keycloakId);
            selectNextPlan.execute(keycloakId);
        }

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

    private void publishSessionCompleteEvent(String keycloakId, Long exerciseId, ExerciseSession currentSession) {

        List<ExerciseSessionCompletedEvent.SetData> setData = currentSession.sets().stream()
                        .map(c -> new ExerciseSessionCompletedEvent.SetData(
                           c.weight().getWeight(),
                           c.reps().getReps(),
                           c.rpe().value(),
                           c.failed()
                        )).toList();


        eventPublisher.publishEvent(new ExerciseSessionCompletedEvent(
                keycloakId,
                exerciseId,
                LocalDateTime.now(),
                setData
        ));
    }
}
