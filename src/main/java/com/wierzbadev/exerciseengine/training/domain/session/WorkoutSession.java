package com.wierzbadev.exerciseengine.training.domain.session;

import com.wierzbadev.exerciseengine.training.domain.session.vo.DayIndex;
import com.wierzbadev.exerciseengine.training.domain.session.vo.PlanId;
import com.wierzbadev.exerciseengine.training.domain.session.vo.WorkoutSessionId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class WorkoutSession {

    private final WorkoutSessionId id;

    private final PlanId planId;
    private final String keycloakId;

    private final DayIndex dayIndex;
    private WorkoutStatus status;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public void completeSession() {
        status = WorkoutStatus.COMPLETED;
        endTime = LocalDateTime.now();
    }

    public static WorkoutSession start(
            PlanId planId,
            String keycloakId,
            DayIndex dayIndex
    ) {
        return new WorkoutSession(
                null,
                planId,
                keycloakId,
                dayIndex,
                WorkoutStatus.ACTIVE,
                LocalDateTime.now(),
                null
        );
    }

    public static WorkoutSession restore(
            WorkoutSessionId id,
            PlanId planId,
            String keycloakId,
            DayIndex dayIndex,
            WorkoutStatus status,
            LocalDateTime startTime,
            LocalDateTime endTime
    ) {
        return new WorkoutSession(
                id,
                planId,
                keycloakId,
                dayIndex,
                status,
                startTime,
                endTime
        );
    }
}
