package com.wierzbadev.exerciseengine.billing.infrastructure.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.cloud.spring.pubsub.support.BasicAcknowledgeablePubsubMessage;
import com.google.cloud.spring.pubsub.support.GcpPubSubHeaders;
import com.wierzbadev.exerciseengine.billing.application.payment.HandleSubscriptionEventsUseCase;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionEvent;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionEventType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
@Slf4j
public class PlayPubSubListener {

    private final HandleSubscriptionEventsUseCase handleSubscriptionEventsUseCase;
    private final ObjectMapper objectMapper;

    @ServiceActivator(inputChannel = "pubsubInputChannel")
    public void handle(Message<?> message) {
        BasicAcknowledgeablePubsubMessage originalMessage =
                (BasicAcknowledgeablePubsubMessage) message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE);

        try {
            String payload = new String((byte[]) message.getPayload(), StandardCharsets.UTF_8);
            log.info("[PUBSUB] Payload: {}", payload);

            SubscriptionEvent event = parse(payload);

            if (event.type() == SubscriptionEventType.UNKNOWN) {
                log.warn("[PUBSUB] Skipping unknown event");
                ack(originalMessage);
                return;
            }

            handleSubscriptionEventsUseCase.execute(event);
            ack(originalMessage);

        } catch (Exception e) {
            log.error("[PUBSUB] Error processing message", e);
            ack(originalMessage);
        }
    }

    private SubscriptionEvent parse(String payload) {
        try {
            JsonNode root = objectMapper.readTree(payload);

            JsonNode sub = root.get("subscriptionNotification");
            if (sub != null) {
                String token = sub.get("purchaseToken").asText();
                String productId = sub.get("subscriptionId").asText();
                int type = sub.get("notificationType").asInt();

                return new SubscriptionEvent(
                        productId,
                        token,
                        mapType(type),
                        null,
                        null
                );
            }

            JsonNode voided = root.get("voidedPurchaseNotification");
            if (voided != null) {
                String token = voided.get("purchaseToken").asText();

                return new SubscriptionEvent(
                        token,
                        null,
                        SubscriptionEventType.REVOKED,
                        null,
                        null
                );
            }

            log.warn("[PUBSUB] Unrecognized payload: {}", payload);
            return new SubscriptionEvent(null, null, SubscriptionEventType.UNKNOWN, null, null);

        } catch (Exception e) {
            throw new RuntimeException("Failed to parse payload", e);
        }
    }

    private void ack(BasicAcknowledgeablePubsubMessage message) {
        if (message != null) {
            message.ack();
        } else {
            log.error("[PUBSUB] Missing original message header");
        }
    }

    private SubscriptionEventType mapType(int type) {
        return switch (type) {
            case 4  -> SubscriptionEventType.PURCHASE;
            case 2  -> SubscriptionEventType.RENEWED;
            case 3  -> SubscriptionEventType.CANCELED;
            case 12 -> SubscriptionEventType.EXPIRED;
            case 13 -> SubscriptionEventType.REVOKED;
            default -> {
                log.warn("[PUBSUB] Unknown notificationType={}", type);
                yield SubscriptionEventType.UNKNOWN;
            }
        };
    }
}