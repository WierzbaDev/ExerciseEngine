package com.wierzbadev.exerciseengine.training.infrastructure.cleaner;

import com.wierzbadev.exerciseengine.training.domain.matching.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class MatchingConfig {

    @Bean
    public PlanMatchingService planMatchingService() {
        List<MatchingRule> rules = List.of(
                new GoalMatchingRule(),
                new ExperienceMatchingRule(),
                new FatigueMatchingRule(),
                new DurationMatchingRule(),
                new LevelMatchingRule()
        );

        return new PlanMatchingService(rules);
    }
}
