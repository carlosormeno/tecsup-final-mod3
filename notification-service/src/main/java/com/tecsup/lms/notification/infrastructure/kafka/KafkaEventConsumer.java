package com.tecsup.lms.notification.infrastructure.kafka;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tecsup.lms.common.event.KafkaTopics;
import com.tecsup.lms.notification.application.usecase.SaveNotificationUseCase;
import com.tecsup.lms.notification.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaEventConsumer {

    private final ObjectMapper objectMapper;
    private final SaveNotificationUseCase saveNotificationUseCase;

    @KafkaListener(
            topics = {KafkaTopics.ENROLLMENT_EVENTS, KafkaTopics.PAYMENT_EVENTS},
            groupId = "notifications-group"
    )
    public void handleEvent(String message) {
        try {
            JsonNode node = objectMapper.readTree(message);
            String eventType = node.get("eventType").asText();

            if (!node.has("userId") || node.get("userId").isNull()) {
                log.warn("Evento sin userId ignorado: {}", eventType);
                return;
            }

            Long userId = node.get("userId").asLong();
            String notificationMessage = buildMessage(eventType, node);

            Notification notification = Notification.builder()
                    .userId(userId)
                    .message(notificationMessage)
                    .sent(false)
                    .build();

            saveNotificationUseCase.execute(notification);

        } catch (Exception e) {
            log.error("Error procesando evento Kafka: {}", e.getMessage(), e);
        }
    }

    private String buildMessage(String eventType, JsonNode node) {
        return switch (eventType) {
            case "EnrollmentCreatedEvent" ->
                    "Inscripción creada al curso " + node.get("courseId").asText() + " con estado " + node.get("status").asText();
            case "EnrollmentUpdatedEvent" ->
                    "Tu inscripción fue actualizada a estado: " + node.get("status").asText();
            case "PaymentApprovedEvent" ->
                    "Pago aprobado por S/. " + node.get("amount").asText();
            case "PaymentRejectedEvent" ->
                    "Pago rechazado: " + node.get("reason").asText();
            default -> "Evento recibido: " + eventType;
        };
    }
}
