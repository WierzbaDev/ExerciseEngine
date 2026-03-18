package com.wierzbadev.exerciseengine.integration.cleaner;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExperienceLevel;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.FatigueProfile;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SplitType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;
import com.wierzbadev.exerciseengine.training.infrastructure.config.DeleteUserUseCase;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.*;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.*;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class DeleteUserIntegrationTest {

    @Autowired
    private EntityManager em;

    @Autowired
    private SpringWorkoutSessionRepository workoutSessionRepository;

    @Autowired
    private SpringJpaTrainingPlan trainingPlanRepository;

    @Autowired
    private SpringUserWorkoutScheduleRepository scheduleRepository;

    @Autowired
    private SpringUserProfileRepository userProfileRepository;


    @Autowired
    private DeleteUserUseCase deleteUserUseCase;

    @Test
    void should_delete_all_user_data() {
        // given
        String keycloakId = "test-user";

        // USER PROFILE
        UserProfileEntity profile = new UserProfileEntity();
        profile.setKeycloakId(keycloakId);

        profile.setGoal(TrainingGoal.STRENGTH);
        profile.setLevel(ExperienceLevel.BEGINNER);
        profile.setProfile(FatigueProfile.MODERATE);
        profile.setDaysPerWeek(3);
        profile.setDurationRange(
                new SessionDurationRangeEmbeddable(30, 60)
        );

        em.persist(profile);

        // PLAN TEMPLATE (required FK)
        PlanTemplateEntity template = new PlanTemplateEntity();
        template.setName("test");
        template.setGoal(TrainingGoal.STRENGTH);
        template.setLevel(ExperienceLevel.BEGINNER);
        template.setFatigue(FatigueProfile.MODERATE);
        template.setSplitType(SplitType.FULL_BODY);

        template.setSessionsPerWeek(3);
        template.setCycleLengthWeeks(4);

        template.setSessionDuration(
                new SessionDurationRangeEmbeddable(30, 60)
        );
        em.persist(template);

        // TRAINING PLAN
        TrainingPlanEntity plan = new TrainingPlanEntity();
        plan.setKeycloakId(keycloakId);
        plan.setActive(true);
        plan.setTemplate(template);
        em.persist(plan);

        // WORKOUT SESSION
        WorkoutSessionEntity session = new WorkoutSessionEntity();
        session.setKeycloakId(keycloakId);
        session.setTrainingPlan(plan);
        session.setStartTime(LocalDateTime.now());
        em.persist(session);

        // EXERCISE SESSION
        ExerciseSessionEntity exerciseSession = new ExerciseSessionEntity();
        exerciseSession.setWorkoutSession(session);
        exerciseSession.setPerformedAt(LocalDateTime.now());
        em.persist(exerciseSession);

        // EXERCISE SET
        ExerciseSetEntity set = new ExerciseSetEntity();
        set.setSession(exerciseSession);
        set.setWeight(100);
        set.setReps(10);
        em.persist(set);

        // SCHEDULE
        UserWorkoutScheduleEntity schedule = new UserWorkoutScheduleEntity();
        schedule.setKeycloakId(keycloakId);
        em.persist(schedule);

        em.flush();
        em.clear();

        // when
        deleteUserUseCase.deleteByKeycloakId(keycloakId);

        em.flush();
        em.clear();

        // then
        assertThat(workoutSessionRepository.findAll()).isEmpty();
        assertThat(trainingPlanRepository.findAll()).isEmpty();
        assertThat(scheduleRepository.findAll()).isEmpty();
        assertThat(userProfileRepository.findAll()).isEmpty();

        Long exerciseSessionsCount = em.createQuery(
                "select count(e) from ExerciseSessionEntity e", Long.class
        ).getSingleResult();

        Long setsCount = em.createQuery(
                "select count(s) from ExerciseSetEntity s", Long.class
        ).getSingleResult();

        assertThat(exerciseSessionsCount).isZero();
        assertThat(setsCount).isZero();
    }
}