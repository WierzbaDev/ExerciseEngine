package com.wierzbadev.exerciseengine.training.domain.profile;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.Set;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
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

    public void changeGoal(TrainingGoal newGoal) {
        this.goal = newGoal;
    }

    public void changeLevel(ExperienceLevel newLevel) {
        this.level = newLevel;
    }

    public void changeFatigueTolerance(FatigueProfile newFatigueTolerance) {
        this.fatigueTolerance = newFatigueTolerance;
    }

    public void changeSessionDuration(SessionDurationRange newSessionDuratio) {
        this.sessionDuration = newSessionDuratio;
    }

    public void changeAvailableEquipments(Set<EquipmentType> newAvailableEquipments) {
        this.availableEquipments = Set.copyOf(newAvailableEquipments);
    }

    public void changeDaysPerWeek(int newDaysPerWeek) {
        if (newDaysPerWeek < 1 || newDaysPerWeek > 7) {
            throw new IllegalArgumentException("Days per week must be between 1 and 7");
        }

        this.daysPerWeek = newDaysPerWeek;
    }
}
