package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.vo.DayIndex;
import com.wierzbadev.exerciseengine.training.domain.session.vo.PlanId;
import com.wierzbadev.exerciseengine.training.domain.session.vo.WorkoutSessionId;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.WorkoutSessionEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WorkoutSessionMapper {

    private final EntityManager em;

    public WorkoutSession toDomain(WorkoutSessionEntity e) {
        return WorkoutSession.restore(
                new WorkoutSessionId(e.getId()),
                new PlanId(e.getTrainingPlan().getId()),
                e.getKeycloakId(),
                new DayIndex(e.getDayIndex()),
                e.getStatus(),
                e.getStartTime(),
                e.getEndTime()
        );
    }

    public WorkoutSessionEntity toEntity(WorkoutSession d) {
        WorkoutSessionEntity entity = new WorkoutSessionEntity();

        if (d.getId() != null) {
            entity.setId(d.getId().id());
        }

        var trainingPlan = em.getReference(
                TrainingPlanEntity.class,
                d.getPlanId().id()
        );

        entity.setTrainingPlan(trainingPlan);
        entity.setKeycloakId(d.getKeycloakId());
        entity.setDayIndex(d.getDayIndex().day());
        entity.setStatus(d.getStatus());
        entity.setStartTime(d.getStartTime());
        entity.setEndTime(d.getEndTime());

        return entity;
    }
}
