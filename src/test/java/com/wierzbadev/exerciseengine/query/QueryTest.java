package com.wierzbadev.exerciseengine.query;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;

@SpringBootTest
@Transactional
public class QueryTest {

    @Autowired
    EntityManager em;

    @BeforeEach
    void setUp() {

    }

    @Test
    void testQuery() {
        var rows = em.createQuery("""
            select 
                tpe.sessionsPerWeek,
                ttp.sessionDuration,
                tpe.sessionsPerWeek * tpe.blockLength,
                ttp.name,
                ed.primaryGroup,
                ed.secondaryGroups,
                tpde.dayIndex,
                ed.name,
                te.sets,
                te.repRangeMin,
                te.repRangeMax
            from TrainingPlanEntity tpe
            join tpe.template ttp
            join ttp.workoutDays tpde
            join tpde.exercises te
            join te.exerciseDefinition ed
            where tpe.keycloakId = :keycloakId
            and tpe.active = true
        """, Object[].class)
                .setParameter("keycloakId", "test-user")
                .getResultList();

        System.out.println("Rows: " + rows.size());
        rows.forEach(row -> System.out.println(Arrays.toString(row)));
    }
}
