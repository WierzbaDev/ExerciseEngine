package com.wierzbadev.exerciseengine.training.application.workout;

import com.wierzbadev.exerciseengine.training.application.trainingplan.query.TrainingPlanQueryRepository;
import com.wierzbadev.exerciseengine.training.application.trainingplan.view.TrainingPlanView;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetTrainingPlanUseCase {

    private final TrainingPlanQueryRepository queryRepository;

    public TrainingPlanView execute(String keycloakId) {
        return queryRepository.findByKeycloakId(keycloakId);
    }
}
