package com.tecsup.lms.common.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventPublisher {

    private final KafkaTemplate<String, DomainEvent> kafkaTemplate;

    public void publish(DomainEvent event) {
        String topic = getTopicFromEvent(event);
        log.info("[Kafka] publicando {} para el topico {}", event.getEventType(), topic);
        kafkaTemplate.send(topic, event.getKey(), event);
    }

    private String getTopicFromEvent(DomainEvent event) {
        if (event instanceof CoursePublishedEvent) {
            return KafkaTopics.COURSE_EVENTS;
        } else if (event instanceof EnrollmentCreatedEvent || event instanceof EnrollmentUpdatedEvent) {
            return KafkaTopics.ENROLLMENT_EVENTS;
        } else if (event instanceof PaymentApprovedEvent || event instanceof PaymentRejectedEvent) {
            return KafkaTopics.PAYMENT_EVENTS;
        } else {
            throw new IllegalArgumentException("Unknown event type: " + event.getEventType());
        }
    }
}
