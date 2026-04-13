package com.wierzbadev.exerciseengine.training.infrastructure.config;

import com.wierzbadev.exerciseengine.training.application.preview.WorkoutPreviewQueryRepository;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.ProgressionFactory;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.*;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Component
@Profile("!dev && !prod")
@RequiredArgsConstructor
@Transactional
public class DevDataInitializer implements CommandLineRunner {

    private final ExerciseDefinitionRepository definitionRepository;
    private final PlanTemplateRepository templateRepository;
    private final TrainingPlanRepository trainingPlanRepository;
    private final WorkoutPreviewQueryRepository repository;

    @Override
    public void run(String... args) {

        ExerciseDefinition benchDefinition =
                ExerciseDefinition.create(
                        null,
                        new ExerciseName("Bench Press"),
                        MuscleGroup.CHEST,
                        Set.of(MuscleGroup.TRICEPS),
                        ExerciseType.MAIN_LIFT
                );

        benchDefinition = definitionRepository.save(benchDefinition);


        PlanTemplate template = PlanTemplate.create(
                "Beginner Push",
                TrainingGoal.HYPERTROPHY,
                ExperienceLevel.BEGINNER,
                FatigueProfile.LOW,
                SplitType.UPPER_LOWER,
                1,
                45,
                75,
                1
        );

        TemplateWorkoutDay day = TemplateWorkoutDay.create(0, "Push day");
        day.addExercise(
                new TemplateExercise(
                        null,
                        benchDefinition.getId(),
                        new Reps(5),
                        new Reps(8),
                        3,
                        ProgressionFactory.create(ProgressionType.DOUBLE),
                        new Weight(2.5)
                )
        );

        template.addTrainingDay(day);

        template = templateRepository.save(template);

        TrainingPlan plan =
                TrainingPlan.createFromTemplate("483ec00d-3b9c-46ff-a454-43d6c28dd9c7", template, 1);

        trainingPlanRepository.saveTrainingPlan(plan);
    }
}