package com.wierzbadev.exerciseengine.training.application.session;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.vo.DayIndex;
import com.wierzbadev.exerciseengine.training.domain.session.vo.PlanId;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StartWorkoutUseCase {

    private final WorkoutSessionRepository repository;
    private final TrainingPlanRepository planRepository;
    private final ExerciseSessionRepository sessionRepository;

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

            session = repository.save(session);
            resumed = false;
        }

        TrainingPlan plan = planRepository.findActiveByKeycloakId(keycloakId)
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));

        List<Exercise> exercises = plan.exercisesForDay(session.getDayIndex().day());

        Set<Long> doneExerciseIds =
                sessionRepository.findDistinctExerciseIds(session.getId().id());

        Long nextExerciseId = exercises.stream()
                .map(Exercise::getId)
                .filter(id -> !doneExerciseIds.contains(id))
                .findFirst()
                .orElse(null);

        return new StartWorkoutResponse(
                session.getId().id(),
                resumed,
                nextExerciseId
        );
    }
}