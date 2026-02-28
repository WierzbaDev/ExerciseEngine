package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringJpaTrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.TrainingPlanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaExerciseRepository implements TrainingPlanRepository {

    private final TrainingPlanMapper trainingPlanMapper;
    private final SpringJpaTrainingPlan jpaTrainingPlan;

    @Override
    public Optional<TrainingPlan> findTrainingPlanByUserId(Long userId) {
        var entity = jpaTrainingPlan.findTrainingPlanEntityByUserId(userId);

        if (entity.isPresent()) {
            var domain = trainingPlanMapper.toDomain(entity.get());
            return Optional.of(domain);
        }

        return Optional.empty();
    }

    @Override
    public void saveTrainingPlan(TrainingPlan trainingPlan) {
        jpaTrainingPlan.save(trainingPlanMapper.toEntity(trainingPlan));
    }
}
