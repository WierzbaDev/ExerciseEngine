package com.wierzbadev.exerciseengine.integration;

import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanCommand;
import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanUseCase;
import com.wierzbadev.exerciseengine.training.application.workout.EvaluateWorkoutUseCase;
import com.wierzbadev.exerciseengine.training.application.workout.GetTrainingPlanUseCase;
import com.wierzbadev.exerciseengine.training.application.workout.SetInput;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.ProgressionFactory;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.*;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
class WorkoutIntegrationTest {

    @Autowired
    private SelectBestPlanUseCase selectBestPlanUseCase;

    @Autowired
    private EvaluateWorkoutUseCase evaluateWorkoutUseCase;

    @Autowired
    private GetTrainingPlanUseCase getTrainingPlanUseCase;


    @Autowired
    private PlanTemplateRepository planTemplateRepository;

    @Autowired
    private ExerciseDefinitionRepository exerciseDefinitionRepository;

    @Test
    void shouldIncreaseRepsWhenRirIsSafe() {

        // 0️⃣ tworzymy definicję ćwiczenia
        var def = exerciseDefinitionRepository.save(
                new ExerciseDefinition(
                        null,
                        new ExerciseName("Bench Press"),
                        MuscleGroup.CHEST,
                        Set.of(),
                        ExerciseType.MAIN_LIFT
                )
        );

        // 0️⃣ tworzymy template
        PlanTemplate template = PlanTemplate.create(
                "Hypertrophy Beginner",
                TrainingGoal.HYPERTROPHY,
                ExperienceLevel.BEGINNER,
                FatigueProfile.LOW,
                SplitType.FULL_BODY,
                3,
                45,
                75,
                4
        );

        template.addExercise(
                new TemplateExercise(
                        null,
                        def.getId(),
                        new Reps(8),
                        new Reps(12),
                        3,
                        ProgressionFactory.create(ProgressionType.REPS),
                        new Weight(2.5)
                )
        );

        planTemplateRepository.save(template);
    }
}
