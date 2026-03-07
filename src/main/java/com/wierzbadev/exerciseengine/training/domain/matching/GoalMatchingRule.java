package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public class GoalMatchingRule implements MatchingRule {

    private static final int MAX = 40;

    @Override
    public int maxScore() {
        return MAX;
    }

    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        return plan.getGoal() == profile.goal() ? MAX : 0;
    }
}
