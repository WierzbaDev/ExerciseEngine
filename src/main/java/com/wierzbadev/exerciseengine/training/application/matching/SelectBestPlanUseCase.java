package com.wierzbadev.exerciseengine.training.application.matching;

import com.wierzbadev.exerciseengine.training.application.schedule.CreateUserWorkoutScheduleUseCase;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileException;
import com.wierzbadev.exerciseengine.training.domain.matching.PlanMatchingService;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfileRepository;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class SelectBestPlanUseCase {

    private final PlanTemplateRepository templateRepository;
    private final PlanMatchingService matchingService;
    private final TrainingPlanRepository trainingPlanRepository;
    private final UserProfileRepository userProfileRepository;
    private final CreateUserWorkoutScheduleUseCase scheduleUseCase;

    @Transactional
    public SelectedPlanView execute(String keycloakId) {

        UserProfile profile = userProfileRepository.findByKeycloakId(keycloakId)
                        .orElseThrow(() -> new UserProfileException(UserProfileError.USER_PROFILE_NOT_FOUND));

        trainingPlanRepository.findActiveByKeycloakId(keycloakId)
                .ifPresent(plan -> {
                    plan.deactivate();
                    trainingPlanRepository.saveTrainingPlan(plan);
                });

        List<PlanTemplate> templates = templateRepository.findAll();

        log.info("Found {} plan templates", templates.size());

        var bestMatch = templates.stream()
                        .map(template -> Map.entry(
                                template,
                                matchingService.match(template, profile)
                        ))
                                .max(Comparator.comparing(e -> e.getValue().percent()))
                                        .orElseThrow(() -> new PlanException(PlanError.PLAN_TEMPLATE_NOT_FOUND));

        PlanTemplate bestPlan = bestMatch.getKey();
        double percent = bestMatch.getValue().percent();

        log.info("Best plan {} for user {} match: {}%", bestPlan.getId(), keycloakId, percent);

        TrainingPlan trainingPlan = TrainingPlan.createFromTemplate(
                keycloakId,
                bestPlan,
                bestPlan.getSessionPerWeek().value()
        );

        var result = trainingPlanRepository.saveTrainingPlan(trainingPlan);

        scheduleUseCase.createSchedule(keycloakId, result.getSessionsPerWeek());

        return new SelectedPlanView(
                result.getId(),
                percent
        );
    }


}
