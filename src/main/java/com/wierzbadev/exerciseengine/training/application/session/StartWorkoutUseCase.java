package com.wierzbadev.exerciseengine.training.application.session;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.vo.DayIndex;
import com.wierzbadev.exerciseengine.training.domain.session.vo.PlanId;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StartWorkoutUseCase {

    private final WorkoutSessionRepository repository;
    private final TrainingPlanRepository planRepository;
    private final ExerciseSessionRepository sessionRepository;
    private final WorkoutSessionCreator creator;

    @Transactional
    public StartWorkoutResponse startWorkout(String keycloakId) {

        Optional<WorkoutSession> active = repository
                .findActiveSessionByKeycloakId(keycloakId);

        WorkoutSession session;
        boolean resumed;

        if (active.isPresent()) {
            session = active.get();
            resumed = true;
        } else {
            TrainingPlan plan = planRepository.findActiveByKeycloakId(keycloakId)
                    .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));

            int dayIndex = plan.getWorkoutsCompletedInWeek();

            session = WorkoutSession.start(
                    new PlanId(plan.getId()),
                    keycloakId,
                    new DayIndex(dayIndex)
            );

            // Handle race condition: if another transaction created the active session,
            // the unique constraint will trigger and we fallback to fetching it.
            try {
                session = creator.create(keycloakId, plan);
                resumed = false;
            } catch (DataIntegrityViolationException e) {
                session = repository.findActiveSessionByKeycloakId(keycloakId)
                        .orElseThrow(() -> new IllegalStateException("Active session should not exist"));
                resumed = true;
            }
        }

        int doneCount = sessionRepository
                .countDistinctExercisesInSession(session.getId().id());

        return map(
                session.getId().id(),
                resumed,
                doneCount
        );
    }

    private StartWorkoutResponse map(Long sessionId, boolean resumed, int doneCount) {
        return new StartWorkoutResponse(
                sessionId,
                resumed,
                doneCount
        );
    }
}