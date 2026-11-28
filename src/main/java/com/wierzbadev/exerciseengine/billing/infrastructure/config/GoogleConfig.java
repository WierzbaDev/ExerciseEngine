package com.wierzbadev.exerciseengine.billing.infrastructure.config;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.androidpublisher.AndroidPublisher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Slf4j
@Configuration
public class GoogleConfig {

    private static final String APPLICATION_NAME = "liftpilot";

    @Bean
    @Profile("prod")
    public AndroidPublisher androidPublisher() throws Exception {
        GoogleCredential credential = GoogleCredential
                .getApplicationDefault()
                .createScoped(List.of("https://www.googleapis.com/auth/androidpublisher"));

        return new AndroidPublisher.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JacksonFactory.getDefaultInstance(),
                credential
        ).setApplicationName(APPLICATION_NAME).build();
    }

    /**
     * Outside prod there are usually no Google Application Default Credentials.
     * This client lets the context start; calls to Google Play will fail at request time.
     */
    @Bean
    @Profile("!prod")
    public AndroidPublisher androidPublisherWithoutCredentials() throws Exception {
        log.warn("Google Play client created without credentials (non-prod profile). Play verification will not work.");

        return new AndroidPublisher.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JacksonFactory.getDefaultInstance(),
                null
        ).setApplicationName(APPLICATION_NAME).build();
    }
}
