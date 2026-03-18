package com.wierzbadev.exerciseengine.integration.cleaner;

import com.wierzbadev.exerciseengine.analytics.infrastructure.cleaner.AnalyticsCleaner;
import com.wierzbadev.exerciseengine.analytics.infrastructure.entity.ExerciseStatEntity;
import com.wierzbadev.exerciseengine.analytics.infrastructure.entity.UserStatsEntity;
import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository.SpringExerciseStatRepository;
import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository.SpringUserStatsRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class AnalyticsCleanerIntegrationTest {

    @Autowired
    private EntityManager em;

    @Autowired
    private SpringExerciseStatRepository statRepository;

    @Autowired
    private SpringUserStatsRepository userStatsRepository;

    @Autowired
    private AnalyticsCleaner cleaner;

    @Test
    void should_delete_all_data() {

        var keycloakId = "user-data";

        ExerciseStatEntity stat =  new ExerciseStatEntity();
        stat.setKeycloakId(keycloakId);
        stat.setReps(5);
        stat.setWeight(24.3);
        stat.setExerciseDefinitionId(3L);
        stat.setDate(LocalDate.now());
        stat.setVolume(23);
        statRepository.save(stat);

        em.persist(stat);

        UserStatsEntity userStat = new UserStatsEntity();
        userStat.setKeycloakId(keycloakId);
        userStat.setLastWorkout(LocalDate.now());
        userStat.setLongestStreak(3);
        userStatsRepository.save(userStat);

        em.persist(userStat);

        em.flush();
        em.clear();

        cleaner.deleteByKeycloakId(keycloakId);



        Long userStatsCount = em.createQuery(
                "select count(e) from UserStatsEntity e", Long.class
        ).getSingleResult();

        Long statsCount = em.createQuery(
                "select count(e) from ExerciseStatEntity e", Long.class
        ).getSingleResult();

        assertThat(userStatsCount).isZero();
        assertThat(statsCount).isZero();
    }
}
