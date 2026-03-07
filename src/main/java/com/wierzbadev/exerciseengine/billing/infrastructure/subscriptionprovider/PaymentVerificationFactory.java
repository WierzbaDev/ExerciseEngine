package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentVerificationFactory {

    private final GooglePlayVerifier googlePlayVerifier;
    private final AppleStoreVerifier appleStoreVerifier;

    public VerificationProvider getProvider(
            Provider provider
    ) {

        return switch (provider) {
            case GOOGLE -> googlePlayVerifier;
            case APPLE -> appleStoreVerifier;
        };
    }
}
