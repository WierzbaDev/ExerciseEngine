package com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.analytics.application.PersonalRecords;
import com.wierzbadev.exerciseengine.analytics.application.PersonalRecordsQuery;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class JpaPersonalRecordsQuery implements PersonalRecordsQuery {

    private final EntityManager em;

    public List<PersonalRecords> getTodayPR(String keycloakId) {
        return em.createQuery("""
            select new com.wierzbadev.exerciseengine.analytics.application.PersonalRecords(
                es.exerciseDefinitionId,
                max(es.weight)
            )
            from ExerciseStatEntity es
            where es.keycloakId = :keycloakId
            and es.date = :today
            group by es.exerciseDefinitionId
        """, PersonalRecords.class)
                .setParameter("keycloakId", keycloakId)
                .setParameter("today", LocalDate.now())
                .getResultList();
    }
}
