package com.wierzbadev.exerciseengine.identity.infrastructure.entity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "outbox_user_events",
        indexes = @Index(name = "idx_outbox_user_events_processed_created", columnList = "processed, created_at")
)
public class OutboxUserEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String eventType;

    @Column(nullable = false)
    private Long aggregateId;

    @Column(nullable = false)
    private String keycloakId;

    @Column(columnDefinition = "text")
    private String payload;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private boolean processed = false;

    public static OutboxUserEventEntity from(
            Long aggregateId,
            String keycloakId,
            Object event,
            ObjectMapper mapper
    ) {

        try {

            String payload = mapper.writeValueAsString(event);

            return new OutboxUserEventEntity(
                    null,
                    event.getClass().getSimpleName(),
                    aggregateId,
                    keycloakId,
                    payload,
                    Instant.now(),
                    false
            );

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Cannot serialize outbox event", e);
        }
    }
}
