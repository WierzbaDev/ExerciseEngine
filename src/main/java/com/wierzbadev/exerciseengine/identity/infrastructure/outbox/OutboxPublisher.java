package com.wierzbadev.exerciseengine.identity.infrastructure.outbox;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wierzbadev.exerciseengine.common.shared.events.UserCreatedEvent;
import com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository.SpringOutboxUserEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    private final SpringOutboxUserEvent repository;
    private final ApplicationEventPublisher publisher;
    private final ObjectMapper objectMapper;

    @Scheduled(fixedRate = 1000)
    @Transactional
    public void publish() {
        var events = repository.findTop100ByProcessedFalseOrderByCreatedAtAsc();

        for (var event : events) {

            try {
                publisher.publishEvent(
                        objectMapper.readValue(event.getPayload(), UserCreatedEvent.class)
                );

                event.setProcessed(true);

                repository.save(event);

            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
