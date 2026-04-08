package com.wierzbadev.exerciseengine.billing.infrastructure.config;

import com.apple.itunes.storekit.model.Environment;
import com.apple.itunes.storekit.verification.SignedDataVerifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.InputStream;
import java.util.Set;

@Configuration
public class AppleConfig {

    @Value("${apple.bundle-id}")
    private String bundleId;

    @Value("${apple.apple-id}")
    private Long appAppleId;

    @Value("${apple.environment}")
    private String env;

    @Bean
    public SignedDataVerifier verifier() {

        Set<InputStream> certs = Set.of(load());

        return new SignedDataVerifier(
                certs,
                bundleId,
                appAppleId,
                getEnvironment(),
                getEnableOnlineChecks()
        );
    }

    private Environment getEnvironment() {
        if (env.equalsIgnoreCase("production")) {
            return Environment.PRODUCTION;
        }
        return Environment.SANDBOX;
    }

    private boolean getEnableOnlineChecks() {
        return env.equalsIgnoreCase("production");
    }

    private InputStream load() {
        InputStream is = getClass().getClassLoader().getResourceAsStream("AppleRootCA-G3.cer");
        if (is == null) {
            throw new IllegalStateException("Missing cert: " + "AppleRootCA-G3.cer");
        }
        return is;
    }
}
