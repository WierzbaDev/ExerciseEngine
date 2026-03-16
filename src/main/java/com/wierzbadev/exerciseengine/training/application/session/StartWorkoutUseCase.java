package com.wierzbadev.exerciseengine.training.application.session;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.vo.DayIndex;
import com.wierzbadev.exerciseengine.training.domain.session.vo.PlanId;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StartWorkoutUseCase {

    private final WorkoutSessionRepository repository;
    private final TrainingPlanRepository planRepository;

    @Transactional
    public WorkoutSession startWorkout(String keycloakId) {

        Optional<WorkoutSession> active = repository
                .findActiveSessionByKeycloakId(keycloakId);

        if (active.isPresent()) {
            return active.get();
        }

        TrainingPlan plan = planRepository.findActiveByKeycloakId(keycloakId)
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));

        int dayIndex = plan.getWorkoutsCompletedInWeek();

        WorkoutSession session = WorkoutSession.start(
                new PlanId(plan.getId()),
                keycloakId,
                new DayIndex(dayIndex)
        );

        return repository.save(session);
    }
}
