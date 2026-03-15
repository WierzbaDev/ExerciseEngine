package com.wierzbadev.exerciseengine.common.config.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Component;

import java.util.concurrent.Callable;

@Component
public class PaymentMetrics {

    private final Counter appleSuccess;
    private final Counter appleFailed;

    private final Counter googleSuccess;
    private final Counter googleFailed;

    private final Timer appleVerificationTimer;
    private final Timer googleVerificationTimer;

    public PaymentMetrics(MeterRegistry registry) {

        appleSuccess = Counter.builder("payment_apple_success_total")
                .description("Successful Apple payments")
                .register(registry);

        appleFailed = Counter.builder("payments_apple_failed_total")
                .description("Failed Apple payments")
                .register(registry);

        googleSuccess = Counter.builder("payment_google_success_total")
                .description("Successful Google payments")
                .register(registry);

        googleFailed = Counter.builder("payments_google_failed_total")
                .description("Failed Google payments")
                .register(registry);

        appleVerificationTimer = Timer.builder("payments_apple_verification_duration")
                .description("Apple payment verification time")
                .register(registry);

        googleVerificationTimer = Timer.builder("payments_google_verification_duration")
                .description("Google payment verification time")
                .register(registry);
    }

    public void appleSuccess() {
        appleSuccess.increment();
    }

    public void appleFailed() {
        appleFailed.increment();
    }

    public void googleSuccess() {
        googleSuccess.increment();
    }

    public void googleFailed() {
        googleFailed.increment();
    }

    public <T> T measureAppleVerification(Callable<T> callable) throws Exception {
        return appleVerificationTimer.recordCallable(callable);
    }

    public <T> T measureGoogleVerification(Callable<T> callable)  throws Exception {
        return googleVerificationTimer.recordCallable(callable);
    }
}
