package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
import com.wierzbadev.exerciseengine.exercise.infrastructure.mapper.TrainingPlanMapper;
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
