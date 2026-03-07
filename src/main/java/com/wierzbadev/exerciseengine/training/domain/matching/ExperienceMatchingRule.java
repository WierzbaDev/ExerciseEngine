package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;

public class ExperienceMatchingRule implements MatchingRule{

    private static final int MAX = 20;

    @Override
    public int maxScore() {
        return MAX;
    }

    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        ExperienceLevel planLevel = plan.getLevel();
        ExperienceLevel userLevel = profile.level();

        if (planLevel == userLevel) {
            return MAX;
        }

        if (userLevel.rank() > planLevel.rank()) {
            return 10;
        }

        return 0;
    }
}
