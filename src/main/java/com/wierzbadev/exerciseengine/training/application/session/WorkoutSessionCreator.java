package com.wierzbadev.exerciseengine.training.application.session;

import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.vo.DayIndex;
import com.wierzbadev.exerciseengine.training.domain.session.vo.PlanId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WorkoutSessionCreator {

    private final WorkoutSessionRepository repository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public WorkoutSession create(String keycloakId, TrainingPlan plan) {

        WorkoutSession session = WorkoutSession.start(
                new PlanId(plan.getId()),
                keycloakId,
                new DayIndex(plan.getWorkoutsCompletedInWeek())
        );

        return repository.save(session);
    }
}
