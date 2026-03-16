package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.application.todayworkout.TodayWorkoutQueryRepository;
import com.wierzbadev.exerciseengine.training.application.todayworkout.TodayWorkoutResponse;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows.PreviewExercise;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa.rows.WorkoutPreviewRow;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaTodayWorkoutQueryRepository implements TodayWorkoutQueryRepository {

    private final EntityManager em;

    @Override
    public TodayWorkoutResponse findByKeycloakId(String keycloakId) {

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
            where tpe.keycloakId = :keycloakId
            and tpe.active = true
            order by wd.dayIndex
        """, WorkoutPreviewRow.class)
        .setParameter("keycloakId", keycloakId)
        .getResultList();

        if (rows.isEmpty()) {
            throw new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER);
        }

        WorkoutPreviewRow today = rows.getFirst();

        SessionDurationRange duration = new SessionDurationRange(
                today.sessionDurationRange().getMinMinutes(),
                today.sessionDurationRange().getMaxMinutes()
        );

        List<PreviewExercise> previewExercises = rows.stream()
                .map(r -> new PreviewExercise(r.name()))
                .toList();

        return new TodayWorkoutResponse(
                today.planName(),
                today.dayIndex(),
                today.exercisesCount(),
                duration,
                previewExercises
        );
    }
}
