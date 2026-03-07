package com.wierzbadev.exerciseengine.training.domain.profile;

import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileException;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;

import java.util.Set;

@Slf4j
@Getter
@Accessors(fluent = true)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@ToString
public class UserProfile {
    private final Long id;
    private final String keycloakId;
    private TrainingGoal goal;
    private ExperienceLevel level;
    private FatigueProfile fatigueTolerance;
    private int daysPerWeek;
    private Set<EquipmentType> availableEquipments;
    private SessionDurationRange sessionDuration;

    public static UserProfile create(
            String keycloakId,
            TrainingGoal goal,
            ExperienceLevel level,
            FatigueProfile fatigueTolerance,
            int daysPerWeek,
            Set<EquipmentType> availableEquipments,
            SessionDurationRange sessionDuration
    ) {
        if (daysPerWeek < 1 || daysPerWeek > 7) {
            throw new IllegalArgumentException("Invalid days per week");
        }

        return new UserProfile(
                null,
                keycloakId,
                goal,
                level,
                fatigueTolerance,
                daysPerWeek,
                availableEquipments,
                sessionDuration
        );
    }

    public static UserProfile restore(
            Long id,
            String keycloakId,
            TrainingGoal goal,
            ExperienceLevel level,
            FatigueProfile fatigueTolerance,
            int daysPerWeek,
            Set<EquipmentType> availableEquipments,
            SessionDurationRange sessionDuration
    ) {

        return new UserProfile(
                id,
                keycloakId,
                goal,
                level,
                fatigueTolerance,
                daysPerWeek,
                availableEquipments,
                sessionDuration
        );
    }

    public void update(
            TrainingGoal goal,
            ExperienceLevel level,
            FatigueProfile fatigueTolerance,
            Integer daysPerWeek,
            Set<EquipmentType> availableEquipments,
            SessionDurationRange sessionDuration
    ) {

        if (daysPerWeek != null)
            if (daysPerWeek < 1 || daysPerWeek > 7) {
                throw new UserProfileException(UserProfileError.USER_PROFILE_INVALID_DATE_OF_WEEK);
            }

        if (goal != null) this.goal = goal;
        if (level != null) this.level = level;
        if (fatigueTolerance != null) this.fatigueTolerance = fatigueTolerance;
        if (sessionDuration != null) this.sessionDuration = sessionDuration;
        if (availableEquipments != null) this.availableEquipments = availableEquipments;
    }
}
