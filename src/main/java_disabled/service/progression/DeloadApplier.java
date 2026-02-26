package com.wierzbadev.exerciseengine.service.progression;

import com.wierzbadev.exerciseengine.model.Exercise;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
import com.wierzbadev.exerciseengine.service.ProgressionApplier;
import org.springframework.stereotype.Component;

@Component
public class DeloadApplier implements ProgressionApplier {

    @Override
    public boolean supports(ProgressionDecision decision) {
        return decision == ProgressionDecision.DELOAD;
    }

    @Override
    public TrainingPlan apply(TrainingPlan currentPlan, Exercise exercise) {
        currentPlan.applyDeload(0.3);
        return currentPlan;
    }
}
