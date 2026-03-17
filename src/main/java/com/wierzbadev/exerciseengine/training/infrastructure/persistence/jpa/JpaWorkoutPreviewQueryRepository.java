package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.application.preview.*;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.SessionDurationRangeEmbeddable;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class JpaWorkoutPreviewQueryRepository implements WorkoutPreviewQueryRepository {

    private final EntityManager em;

    @Override
    public TrainingPlanPreviewResponse findByKeycloakId(String keycloakId) {
        var rows = em.createQuery("""
            select
                tpe.sessionsPerWeek,
                ttp.sessionDuration,
                tpe.sessionsPerWeek * tpe.blockLength,
                tpde.dayIndex,
                tpde.name,
                ed.id,
                ed.name,
                te.sets,
                te.repRangeMin,
                te.repRangeMax,
                ttp.name,
                ttp.level
        
            from TrainingPlanEntity tpe
            join tpe.template ttp
            join ttp.workoutDays tpde
            join tpde.exercises te
            join te.exerciseDefinition ed
        
            where tpe.keycloakId = :keycloakId
            and tpe.active = true
        """, Object[].class)
                .setParameter("keycloakId", keycloakId)
                .getResultList();

        if (rows.isEmpty()) {
            throw new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER);
        }

        Map<Integer, List<TrainingExerciseView>> exercisesByDay = new LinkedHashMap<>();
        Map<Integer, String> dayNames = new LinkedHashMap<>();

        for (Object[] r : rows) {

            int dayIndex = (Integer) r[3];
            String dayName = (String) r[4];

            dayNames.putIfAbsent(dayIndex, dayName);

            TrainingExerciseView exercise = new TrainingExerciseView(
                    (Long) r[5],
                    (String) r[6],
                    (Integer) r[7],
                    (Integer) r[8],
                    (Integer) r[9]
            );

            exercisesByDay
                    .computeIfAbsent(dayIndex, k -> new ArrayList<>())
                    .add(exercise);
        }

        List<TrainingDayView> days = exercisesByDay.entrySet()
                .stream()
                .map(e -> new TrainingDayView(
                        e.getKey(),
                        dayNames.get(e.getKey()),
                        e.getValue()
                ))
                .toList();

        List<TrainingSplitDay> splitDays = dayNames.entrySet()
                .stream()
                .map(e -> new TrainingSplitDay(
                        "DAY " + e.getKey(),
                        e.getValue()
                ))
                .toList();

        Object[] first = rows.get(0);

        Integer sessionsPerWeek = (Integer) first[0];

        SessionDurationRangeEmbeddable emb =
                (SessionDurationRangeEmbeddable) first[1];

        SessionDurationRange sessionDurationRange =
                new SessionDurationRange(
                        emb.getMinMinutes(),
                        emb.getMaxMinutes()
                );

        Integer workoutsInPlan = (Integer) first[2];

        String planName = (String) first[10];
        ExperienceLevel level = (ExperienceLevel) first[11];

        return new TrainingPlanPreviewResponse(
                planName,
                level,
                sessionsPerWeek,
                sessionDurationRange,
                workoutsInPlan,
                splitDays,
                days
        );
    }
}
