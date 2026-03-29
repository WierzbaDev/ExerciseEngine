package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.application.todayworkout.TodayWorkoutQueryRepository;
import com.wierzbadev.exerciseengine.training.application.todayworkout.TodayWorkoutResponse;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows.PreviewExercise;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows.WorkoutPreviewRow;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;

@Slf4j
@Repository
@RequiredArgsConstructor
public class JpaTodayWorkoutQueryRepository implements TodayWorkoutQueryRepository {

    private final EntityManager em;

    @Override
    public TodayWorkoutResponse findByKeycloakId(String keycloakId) {

        var plan = em.createQuery("""
        select t
        from TrainingPlanEntity t
        where t.keycloakId = :keycloakId
        and t.active = true
    """, TrainingPlanEntity.class)
                .setParameter("keycloakId", keycloakId)
                .getResultStream()
                .findFirst()
                .orElseThrow(() -> new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER));

        int dayIndex = plan.getWorkoutsCompletedInWeek();

        var rows = em.createQuery("""
        select new com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows.WorkoutPreviewRow(
            pte.name,
            wd.dayIndex,
            size(wd.exercises),
            pte.sessionDuration,
            ed.name
        )
        from TrainingPlanEntity tpe
        join tpe.template pte
        join pte.workoutDays wd
        join wd.exercises tee
        join tee.exerciseDefinition ed
        where tpe.id = :planId
        and wd.dayIndex = :dayIndex
    """, WorkoutPreviewRow.class)
                .setParameter("planId", plan.getId())
                .setParameter("dayIndex", dayIndex)
                .getResultList();

        if (rows.isEmpty()) {
            log.warn("[TODAY WORKOUT] No rows found for keycloakId: {}", keycloakId);
            throw new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER);
        }

        WorkoutPreviewRow first = rows.getFirst();

        SessionDurationRange duration = new SessionDurationRange(
                first.sessionDurationRange().getMinMinutes(),
                first.sessionDurationRange().getMaxMinutes()
        );

        List<PreviewExercise> previewExercises = rows.stream()
                .map(r -> new PreviewExercise(r.name()))
                .toList();

        return new TodayWorkoutResponse(
                first.planName(),
                first.dayIndex(),
                first.exercisesCount(),
                duration,
                previewExercises
        );
    }
}
