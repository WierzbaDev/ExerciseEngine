package com.wierzbadev.exerciseengine.billing.infrastructure.config;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.androidpublisher.AndroidPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class GoogleConfig {

    @Bean
    public AndroidPublisher androidPublisher() throws Exception {
        GoogleCredential credential = GoogleCredential
                .getApplicationDefault()
                .createScoped(List.of("https://www.googleapis.com/auth/androidpublisher"));

        return new AndroidPublisher.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JacksonFactory.getDefaultInstance(),
                credential
        ).setApplicationName("liftpilot").build();
    }
}
