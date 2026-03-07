package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public interface MatchingRule {

    int maxScore();
    int score(PlanTemplate plan, UserProfile profile);
}
