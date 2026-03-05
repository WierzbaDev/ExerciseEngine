package com.wierzbadev.exerciseengine.training.application.matching;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.matching.PlanMatchingService;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.shared.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplateRepository;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SelectBestPlanUseCase {

    private final PlanTemplateRepository templateRepository;
    private final PlanMatchingService matchingService;
    private final TrainingPlanRepository trainingPlanRepository;

    @Transactional
    public Long execute(String keycloakId, SelectBestPlanCommand command) {

        UserProfile profile = new UserProfile(
                command.goal(),
                command.level(),
                command.fatigue(),
                command.daysPerWeek(),
                command.availableEquipment(),
                new SessionDurationRange(
                        command.minMinutes(),
                        command.maxMinutes()
                )
        );

        trainingPlanRepository.findActiveByKeycloakId(keycloakId)
                .ifPresent(plan -> {
                    plan.deactivate();
                    trainingPlanRepository.saveTrainingPlan(plan);
                });

        List<PlanTemplate> templates = templateRepository.findAll();

        PlanTemplate bestPlan = templates.stream()
                .max(Comparator.comparing(
                        template -> matchingService
                                .match(template, profile)
                                .percent()

                ))
                .orElseThrow(() -> new PlanException(PlanError.PLAN_TEMPLATE_NOT_FOUND));

        TrainingPlan trainingPlan = TrainingPlan.createFromTemplate(
                keycloakId,
                bestPlan
        );

        var result = trainingPlanRepository.saveTrainingPlan(trainingPlan);

        return result.getId();
    }


}
