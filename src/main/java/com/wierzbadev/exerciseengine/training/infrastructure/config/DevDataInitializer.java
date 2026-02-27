package com.wierzbadev.exerciseengine.training.infrastructure.config;

import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseStateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.TrainingPlanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class DevDataInitializer implements CommandLineRunner {

    private final TrainingPlanRepository trainingPlanRepository;
    private final TrainingPlanMapper mapper;

    @Override
    public void run(String... args) throws Exception {
        TrainingPlanEntity plan = new TrainingPlanEntity();
        plan.setUserId(1L);

        ExerciseStateEntity bench = new ExerciseStateEntity();
        bench.setName("Bench Press");
        bench.setCurrentLoad(100);
        bench.setCurrentReps(5);
        bench.setIncrementWeight(2.5);
        bench.setRepsIncrement(1);
        bench.setRepRangeMin(5);
        bench.setRepRangeMax(8);
        bench.setProgressionType("LOAD");

        bench.setTrainingPlan(plan);
        plan.getExercises().add(bench);

        TrainingPlan entity = mapper.toDomain(plan);

        trainingPlanRepository.saveTrainingPlan(entity);
    }
}
