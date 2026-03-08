package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.application.trainingplan.query.TrainingPlanQueryRepository;
import com.wierzbadev.exerciseengine.training.application.trainingplan.view.ExerciseView;
import com.wierzbadev.exerciseengine.training.application.trainingplan.view.TrainingPlanView;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaTrainingPlanQueryRepository implements TrainingPlanQueryRepository {

    private final EntityManager entityManager;

    @Override
    public TrainingPlanView findByKeycloakId(String keycloakId) {
        var rows = entityManager.createQuery("""
            select
                tp.id,
                tp.currentWeek,
                tp.blockLength,
                es.id,
                d.name,
                es.currentLoad,
                es.currentReps,
                es.sets,
                es.dayIndex,
                ttp.sessionsPerWeek
            from ExerciseStateEntity  es
            join es.trainingPlan tp
            join es.exerciseDefinition d
            join tp.template ttp
            where tp.keycloakId = :keycloakId
            and tp.active = true
        """, Object[].class)
        .setParameter("keycloakId", keycloakId)
        .getResultList();

        if (rows.isEmpty()) {
            throw new PlanException(PlanError.NO_FOUND_PLAN_FOR_USER);
        }

        Long planId = (Long) rows.get(0)[0];
        Integer currentWeek = (Integer) rows.get(0)[1];
        Integer blockLength = (Integer) rows.get(0)[2];

        List<ExerciseView> exercises = rows.stream()
                .map(r -> new ExerciseView(
                        (Long) r[3],
                        (String) r[4],
                        (Double) r[5],
                        (Integer) r[6],
                        (Integer) r[7],
                        (Integer) r[8]
                ))
                .toList();

        Integer sessionsPerWeek = (Integer) rows.get(0)[9];

        return new TrainingPlanView(
                planId,
                keycloakId,
                currentWeek,
                blockLength,
                sessionsPerWeek,
                exercises
        );
    }
}
