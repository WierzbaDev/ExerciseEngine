package com.wierzbadev.exerciseengine.terms.infrastructure.mapper;

import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptance;
import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsAcceptanceEntity;
import org.springframework.stereotype.Component;

@Component
public class TermsAcceptanceMapper {

    public TermsAcceptance toDomain(TermsAcceptanceEntity e) {
        return TermsAcceptance.restore(
                e.getId(),
                e.getUserId(),
                new TermsId(e.getTermsId()),
                e.getAcceptedAt()
        );
    }

    public TermsAcceptanceEntity toEntity(TermsAcceptance d) {
        TermsAcceptanceEntity entity = new TermsAcceptanceEntity();

        entity.setUserId(d.getUserId());
        entity.setTermsId(d.getTermsId().value());
        entity.setAcceptedAt(d.getAcceptedAt());

        return entity;
    }
}
