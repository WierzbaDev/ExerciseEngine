package com.wierzbadev.exerciseengine.service.progression;

import com.wierzbadev.exerciseengine.model.Exercise;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
import com.wierzbadev.exerciseengine.service.ProgressionApplier;
import org.springframework.stereotype.Component;

@Component
public class LocalRegression implements ProgressionApplier {

    @Override
    public boolean supports(ProgressionDecision decision) {
        return decision == ProgressionDecision.LOCAL_REGRESSION;
    }

    @Override
    public TrainingPlan apply(TrainingPlan currentPlan, Exercise exercise) {
        // exercise.decreaseLoadByPercent
        // return plan
        currentPlan.applyRegression(exercise);
        return currentPlan;
    }
}
