package com.wierzbadev.exerciseengine.training.domain.schedule;

import com.wierzbadev.exerciseengine.training.domain.schedule.vo.UserWorkoutScheduleId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.DayOfWeek;
import java.util.Set;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UserWorkoutSchedule {

    private final UserWorkoutScheduleId id;
    private final String keycloakId;
    private Set<DayOfWeek> trainingDays;

    public static UserWorkoutSchedule of(String keycloakId, int sessions) {

        var days = generateDays(sessions);

        return new UserWorkoutSchedule(
                null,
                keycloakId,
                days
        );
    }

    public static UserWorkoutSchedule restore(
            UserWorkoutScheduleId id,
            String keycloakId,
            Set<DayOfWeek> trainingDays
    ) {
        return new UserWorkoutSchedule(
                id,
                keycloakId,
                trainingDays
        );
    }

    private static Set<DayOfWeek> generateDays(int sessions) {
        return switch (sessions) {
            case 1 -> Set.of(DayOfWeek.MONDAY);

            case 2 -> Set.of(
                    DayOfWeek.MONDAY,
                    DayOfWeek.THURSDAY
            );

            case 3 -> Set.of(
                    DayOfWeek.MONDAY,
                    DayOfWeek.WEDNESDAY,
                    DayOfWeek.FRIDAY
            );

            case 4 -> Set.of(
                    DayOfWeek.MONDAY,
                    DayOfWeek.TUESDAY,
                    DayOfWeek.THURSDAY,
                    DayOfWeek.FRIDAY
            );

            case 5 -> Set.of(
                    DayOfWeek.MONDAY,
                    DayOfWeek.TUESDAY,
                    DayOfWeek.WEDNESDAY,
                    DayOfWeek.THURSDAY,
                    DayOfWeek.FRIDAY
            );

            case 6 -> Set.of(
                    DayOfWeek.MONDAY,
                    DayOfWeek.TUESDAY,
                    DayOfWeek.WEDNESDAY,
                    DayOfWeek.THURSDAY,
                    DayOfWeek.FRIDAY,
                    DayOfWeek.SATURDAY
            );

            default -> throw new IllegalArgumentException("Unsupported sessions: " + sessions);
        };
    }
}
