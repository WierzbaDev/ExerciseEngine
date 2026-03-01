package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.shared.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;

public interface MatchingRule {

    int score(PlanTemplate plan, UserProfile profile);
}
