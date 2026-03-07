package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public class LevelMatchingRule implements MatchingRule {

    private static final int MAX = 25;

    @Override
    public int maxScore() {
        return MAX;
    }

    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        if (plan.getGoal() == profile.goal()) {
            return MAX;
        }

        if (plan.getLevel().isCloseTo(profile.level())) {
            return 10;
        }

        return 0;
    }
}
