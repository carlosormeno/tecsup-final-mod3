package com.tecsup.lms.enrollment.infrastructure.kafka;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tecsup.lms.common.event.KafkaTopics;
import com.tecsup.lms.enrollment.application.usecase.UpdateEnrollmentStatusUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaPaymentConsumer {

    private final ObjectMapper objectMapper;
    private final UpdateEnrollmentStatusUseCase updateEnrollmentStatusUseCase;

    @KafkaListener(topics = KafkaTopics.PAYMENT_EVENTS, groupId = "enrollment-group")
    public void handlePaymentEvent(String message) {
        try {
            JsonNode node = objectMapper.readTree(message);
            String eventType = node.get("eventType").asText();
            Long enrollmentId = node.get("enrollmentId").asLong();

            String newStatus = switch (eventType) {
                case "PaymentApprovedEvent" -> "ACTIVE";
                case "PaymentRejectedEvent" -> "CANCELLED";
                default -> null;
            };

            if (newStatus != null) {
                updateEnrollmentStatusUseCase.execute(enrollmentId, newStatus);
                log.info("Enrollment {} updated to {} via payment event", enrollmentId, newStatus);
            }

        } catch (Exception e) {
            log.error("Error processing payment event: {}", e.getMessage(), e);
        }
    }
}
