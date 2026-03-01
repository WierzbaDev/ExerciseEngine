package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.shared.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public class GoalMatchingRule implements MatchingRule {

    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        if (plan.getGoal() == profile.goal()) {
            return 40;
        }

        return 0;
    }
}
