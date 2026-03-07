package com.wierzbadev.exerciseengine.training.domain.matching;

import com.wierzbadev.exerciseengine.training.domain.matching.valueobject.MatchingResult;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class PlanMatchingService {

    private final List<MatchingRule> rules;

    public MatchingResult match(PlanTemplate plan, UserProfile profile) {
        int totalScore = 0;
        int maxScore = 0;

        for (MatchingRule rule : rules) {
            totalScore += rule.score(plan, profile);
            maxScore += rule.maxScore();
        }

        int percent = (int) ((totalScore * 100.0) / maxScore);

        return new MatchingResult(totalScore, maxScore, percent);
    }
}
