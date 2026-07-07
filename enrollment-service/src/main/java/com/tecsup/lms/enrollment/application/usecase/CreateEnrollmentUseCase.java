package com.tecsup.lms.enrollment.application.usecase;

import com.tecsup.lms.common.event.EnrollmentCreatedEvent;
import com.tecsup.lms.common.event.KafkaEventPublisher;
import com.tecsup.lms.enrollment.domain.exception.EnrollmentValidationException;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.port.CourseValidationPort;
import com.tecsup.lms.enrollment.domain.port.UserValidationPort;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class CreateEnrollmentUseCase {

    private final EnrollmentRepository enrollmentRepository;
    private final UserValidationPort userValidationPort;
    private final CourseValidationPort courseValidationPort;
    private final KafkaEventPublisher eventPublisher;

    public Enrollment execute(Long userId, Long courseId) {
        log.debug("Creating enrollment for userId={} courseId={}", userId, courseId);

        if (!userValidationPort.existsById(userId)) {
            throw new EnrollmentValidationException("User not found with id: " + userId);
        }

        if (!courseValidationPort.existsAndIsPublished(courseId)) {
            throw new EnrollmentValidationException("Course not found or not published with id: " + courseId);
        }

        Enrollment enrollment = Enrollment.builder()
                .userId(userId)
                .courseId(courseId)
                .status("PENDING_PAYMENT")
                .build();

        Enrollment saved = enrollmentRepository.save(enrollment);

        EnrollmentCreatedEvent event = new EnrollmentCreatedEvent(
                String.valueOf(saved.getId()),
                String.valueOf(saved.getUserId()),
                String.valueOf(saved.getCourseId()),
                saved.getStatus()
        );
        eventPublisher.publish(event);
        log.info("Enrollment created id={} and event published", saved.getId());

        return saved;
    }
}
