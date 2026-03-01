package com.wierzbadev.exerciseengine.service.progression;

import com.wierzbadev.exerciseengine.model.Exercise;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.TrainingPlan;
import com.wierzbadev.exerciseengine.service.ProgressionApplier;
import org.springframework.stereotype.Component;

@Component
public class IncreaseApplier implements ProgressionApplier {

    @Override
    public boolean supports(ProgressionDecision decision) {
        return decision == ProgressionDecision.INCREASE;
    }

    @Override
    public TrainingPlan apply(TrainingPlan currentPlan, Exercise exercise) {
        // get exercise profile

        // check profile mode

        // increase reps or weight

        currentPlan.applyIncrease(exercise);
        return currentPlan;
    }
}
