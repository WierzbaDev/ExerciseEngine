package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;

public class DurationMatchingRule implements MatchingRule {

    private static final int MAX = 10;

    @Override
    public int maxScore() {
        return MAX;
    }

    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        SessionDurationRange planRange = plan.getSessionDuration();
        SessionDurationRange userRange = profile.sessionDuration();

        if (planRange.fullyFitsWithin(userRange)) {
            return MAX;
        }

        if (planRange.overlaps(userRange)) {
            return 5;
        }

        return 0;
    }
}
