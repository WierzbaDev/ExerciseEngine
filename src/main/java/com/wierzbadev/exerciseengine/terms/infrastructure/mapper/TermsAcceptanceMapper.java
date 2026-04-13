package com.wierzbadev.exerciseengine.terms.infrastructure.mapper;

import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptance;
import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsAcceptanceEntity;
import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TermsAcceptanceMapper {

    private final EntityManager em;

    public TermsAcceptance toDomain(TermsAcceptanceEntity e) {
        return TermsAcceptance.restore(
                e.getId(),
                e.getKeycloakId(),
                new TermsId(e.getTerms().getId()),
                e.getAcceptedAt()
        );
    }

    public TermsAcceptanceEntity toEntity(TermsAcceptance d) {
        TermsAcceptanceEntity entity = new TermsAcceptanceEntity();

        var terms = em.getReference(
                TermsEntity.class,
                d.getTermsId().value()
        );

        entity.setKeycloakId(d.getKeycloakId());
        entity.setTerms(terms);
        entity.setAcceptedAt(d.getAcceptedAt());

        return entity;
    }
}
