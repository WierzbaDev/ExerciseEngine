package com.wierzbadev.exerciseengine.analytics.infrastructure.mapper;

import com.wierzbadev.exerciseengine.analytics.domain.UserStats;
import com.wierzbadev.exerciseengine.analytics.domain.vo.Streak;
import com.wierzbadev.exerciseengine.analytics.domain.vo.UserStatsId;
import com.wierzbadev.exerciseengine.analytics.infrastructure.entity.UserStatsEntity;
import org.springframework.stereotype.Component;

@Component
public class UserStatsMapper {

    public UserStats toDomain(UserStatsEntity e) {
        return UserStats.restore(
                new UserStatsId(e.getId()),
                e.getKeycloakId(),
                new Streak(e.getCurrentStreak()),
                new Streak(e.getLongestStreak()),
                e.getLastWorkout()
        );
    }

    public UserStatsEntity toEntity(UserStats d) {
        UserStatsEntity entity = new UserStatsEntity();

        if (d.getId() != null) {
            entity.setId(d.getId().id());
        }

        entity.setKeycloakId(d.getKeycloakId());
        entity.setCurrentStreak(d.getCurrentStreak().value());
        entity.setLongestStreak(d.getLongestStreak().value());
        entity.setLastWorkout(d.getLastWorkout());

        return entity;
    }
}
