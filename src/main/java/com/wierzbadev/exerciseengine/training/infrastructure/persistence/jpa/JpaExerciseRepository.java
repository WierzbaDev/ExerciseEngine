package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.PlanTemplateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringJpaTrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.TrainingPlanMapper;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaExerciseRepository implements TrainingPlanRepository {

    private final TrainingPlanMapper trainingPlanMapper;
    private final SpringJpaTrainingPlan jpaTrainingPlan;
    private final EntityManager entityManager;

    @Override
    public Optional<TrainingPlan> findTrainingPlanByUserId(String keycloakId) {
        var entity = jpaTrainingPlan.findFirstByKeycloakIdOrderByIdDesc(keycloakId);

        if (entity.isPresent()) {
            var domain = trainingPlanMapper.toDomain(entity.get());
            return Optional.of(domain);
        }

        return Optional.empty();
    }

    @Override
    public TrainingPlan saveTrainingPlan(TrainingPlan trainingPlan) {

        PlanTemplateEntity templateRef =
                entityManager.getReference(
                        PlanTemplateEntity.class,
                        trainingPlan.getTemplateId()
                );

        TrainingPlanEntity entity =
                trainingPlanMapper.toEntity(
                        trainingPlan,
                        templateRef,
                        id -> entityManager.getReference(
                                ExerciseDefinitionEntity.class,
                                id
                        )
                );

        var saved = entityManager.merge(entity);

        return trainingPlanMapper.toDomain(saved);
    }

    @Override
    public Optional<TrainingPlan> findActiveByKeycloakId(String keycloakId) {
        return jpaTrainingPlan.findByActiveAndKeycloakId(true, keycloakId)
                .map(trainingPlanMapper::toDomain);
    }

    @Override
    public void deactivateAll(String keycloakId) {
        jpaTrainingPlan.deactivateAll(keycloakId);
    }
}
