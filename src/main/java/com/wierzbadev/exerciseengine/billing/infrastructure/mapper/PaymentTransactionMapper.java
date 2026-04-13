package com.wierzbadev.exerciseengine.billing.infrastructure.mapper;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.infrastructure.entity.PaymentTransactionEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentTransactionMapper {

    public PaymentTransaction toDomain(PaymentTransactionEntity e) {
        return PaymentTransaction.restore(
                e.getId(),
                new UserId(e.getKeycloakId()),
                e.getProvider(),
                e.getProductId(),
                e.getStatus(),
                e.getProviderTransactionId(),
                e.getExpiryAt(),
                e.getPaymentState(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    public PaymentTransactionEntity toEntity(PaymentTransaction d) {
        PaymentTransactionEntity entity = new PaymentTransactionEntity();

        entity.setId(d.getId());
        entity.setKeycloakId(d.getUserId().keycloakId());
        entity.setProvider(d.getProvider());
        entity.setStatus(d.getStatus());
        entity.setProviderTransactionId(d.getProviderTransactionId());
        entity.setExpiryAt(d.getExpiryTime());
        entity.setPaymentState(d.getPaymentState());
        entity.setProductId(d.getProductId());
        entity.setCreatedAt(d.getCreatedAt());
        entity.setUpdatedAt(d.getUpdatedAt());

        return entity;
    }
}
