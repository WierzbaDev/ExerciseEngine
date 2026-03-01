package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.shared.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public class ExperienceMatchingRule implements MatchingRule{
    @Override
    public int score(PlanTemplate plan, UserProfile profile) {
        return 0;
    }
}
