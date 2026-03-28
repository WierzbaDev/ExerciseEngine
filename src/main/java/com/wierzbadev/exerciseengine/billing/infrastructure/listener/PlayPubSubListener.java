package com.wierzbadev.exerciseengine.billing.infrastructure.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.cloud.spring.pubsub.support.BasicAcknowledgeablePubsubMessage;
import com.google.cloud.spring.pubsub.support.GcpPubSubHeaders;
import com.wierzbadev.exerciseengine.billing.application.payment.PaymentVerificationCommand;
import com.wierzbadev.exerciseengine.billing.application.payment.VerifyPaymentTransactionUseCase;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
@RequiredArgsConstructor
@Slf4j
public class PlayPubSubListener {

    private final VerifyPaymentTransactionUseCase useCase;
    private final ObjectMapper objectMapper;

    @ServiceActivator(inputChannel = "pubsubInputChannel")
    public void handle(Message<?> message) {
        BasicAcknowledgeablePubsubMessage originalMessage =
                (BasicAcknowledgeablePubsubMessage) message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE);

        try {
            String payload = new String((byte[]) message.getPayload());

            PlayNotification notification = parse(payload);

            PaymentVerificationCommand cmd = mapToCommand(notification);

            useCase.execute(null, cmd);

            ack(originalMessage);

        } catch (Exception e) {
            log.error("Error processing PubSub", e);
            ack(originalMessage);
        }
    }

    private void ack(BasicAcknowledgeablePubsubMessage message) {
        if (message != null) {
            message.ack();
        } else {
            log.error("Missing PubSub original message header");
        }
    }

    private PaymentVerificationCommand mapToCommand(PlayNotification n) {
        return new PaymentVerificationCommand(
                Provider.GOOGLE,
                n.getProductId(),
                n.getPurchaseToken()
        );
    }

    private PlayNotification parse(String payload) {
        try {
            byte[] decoded = Base64.getDecoder().decode(payload);

            String json = new String(decoded);

            JsonNode root = objectMapper.readTree(json);

            JsonNode sub = root.get("subscriptionNotification");

            if (sub == null) {
                throw new RuntimeException("Missing subscriptionNotification");
            }

            PlayNotification n = new PlayNotification();
            n.setPurchaseToken(sub.get("purchaseToken").asText());
            n.setProductId(sub.get("subscriptionId").asText());
            n.setNotificationType(sub.get("notificationType").asInt());

            return n;
        } catch (Exception e) {
            throw new RuntimeException("Error processing PubSub original message", e);
        }
    }
}
