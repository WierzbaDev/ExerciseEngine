package com.wierzbadev.exerciseengine.analytics.domain;

import com.wierzbadev.exerciseengine.analytics.domain.vo.Streak;
import com.wierzbadev.exerciseengine.analytics.domain.vo.UserStatsId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UserStats {

    private final UserStatsId id;

    private String keycloakId;

    private Streak currentStreak;
    private Streak longestStreak;

    private LocalDate lastWorkout;

    public void registerWorkout(LocalDate today) {
        if (lastWorkout == null) {
            currentStreak = new Streak(1);
        }

        else if (lastWorkout.equals(today.minusDays(1))) {
            currentStreak = currentStreak.nextDay();
        }

        else if (!lastWorkout.equals(today)) {
            currentStreak = currentStreak.reset();
        }

        lastWorkout = today;
    }

    public static UserStats create(
            String keycloakId
    ) {
        return new UserStats(
                null,
                keycloakId,
                Streak.zero(),
                Streak.zero(),
                null
        );
    }

    public static UserStats restore(
        UserStatsId id,
        String keycloakId,
        Streak currentStreak,
        Streak longestStreak,
        LocalDate lastWorkout
    ) {
        return new UserStats(
                id,
                keycloakId,
                currentStreak,
                longestStreak,
                lastWorkout
        );
    }
}
