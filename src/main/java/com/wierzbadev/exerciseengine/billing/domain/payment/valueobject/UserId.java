package com.wierzbadev.exerciseengine.billing.domain.payment.valueobject;

public record UserId(String keycloakId) {
    public  UserId {
        if (keycloakId == null) {
            throw new RuntimeException("keycloakId cannot be null");
        }
    }
}
