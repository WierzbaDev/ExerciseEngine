package com.wierzbadev.exerciseengine.training.application.profile;

import com.wierzbadev.exerciseengine.training.application.profile.command.CreateDefaultCommand;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileException;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfile;
import com.wierzbadev.exerciseengine.training.domain.profile.UserProfileRepository;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.FatigueProfile;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class DefaultProfileUseCase {

    private final UserProfileRepository repository;

    @Transactional
    public void execute(String keycloakId, CreateDefaultCommand cmd) {

        if (repository.existsByKeycloakId(keycloakId)) {
            throw new UserProfileException(UserProfileError.USER_PROFILE_ALREADY_EXISTS);
        }

        TrainingGoal goal = cmd.goal() == null ? TrainingGoal.HYPERTROPHY : cmd.goal();
        ExperienceLevel level = cmd.level() == null ? ExperienceLevel.BEGINNER : cmd.level();
        FatigueProfile fatigueProfile = cmd.fatigueTolerance() == null ? FatigueProfile.MODERATE : cmd.fatigueTolerance();
        int days = cmd.daysPerWeek() == null ? 3 : cmd.daysPerWeek();
        SessionDurationRange durationRange = cmd.sessionDuration() == null ? new SessionDurationRange(30, 180) : cmd.sessionDuration();

        UserProfile profile = UserProfile.create(
                keycloakId,
                goal,
                level,
                fatigueProfile,
                days,
                null,
                durationRange
        );

        repository.save(profile);
    }
}
