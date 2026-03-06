package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public class FatigueMatchingRule implements MatchingRule {

    private static final int MAX = 15;

    @Override
    public int maxScore() {
        return MAX;
    }

    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        return plan.getFatigue().canHandle(plan.getFatigue())
                ? MAX
                : 0;
    }
}
