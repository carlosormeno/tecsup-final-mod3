package com.tecsup.lms.enrollment.infrastructure.config;

import com.tecsup.lms.common.event.KafkaEventPublisher;
import com.tecsup.lms.enrollment.application.service.EnrollmentApplicationService;
import com.tecsup.lms.enrollment.application.usecase.*;
import com.tecsup.lms.enrollment.domain.port.CourseValidationPort;
import com.tecsup.lms.enrollment.domain.port.UserValidationPort;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfig {

    @Bean
    public GetAllEnrollmentsUseCase getAllEnrollmentsUseCase(EnrollmentRepository enrollmentRepository) {
        return new GetAllEnrollmentsUseCase(enrollmentRepository);
    }

    @Bean
    public GetEnrollmentByIdUseCase getEnrollmentByIdUseCase(EnrollmentRepository enrollmentRepository) {
        return new GetEnrollmentByIdUseCase(enrollmentRepository);
    }

    @Bean
    public UpdateEnrollmentStatusUseCase updateEnrollmentStatusUseCase(EnrollmentRepository enrollmentRepository) {
        return new UpdateEnrollmentStatusUseCase(enrollmentRepository);
    }

    @Bean
    public CreateEnrollmentUseCase createEnrollmentUseCase(
            EnrollmentRepository enrollmentRepository,
            UserValidationPort userValidationPort,
            CourseValidationPort courseValidationPort,
            KafkaEventPublisher kafkaEventPublisher) {
        return new CreateEnrollmentUseCase(
                enrollmentRepository,
                userValidationPort,
                courseValidationPort,
                kafkaEventPublisher);
    }

    @Bean
    public GetEnrollmentsByUserIdUseCase getEnrollmentsByUserIdUseCase(EnrollmentRepository enrollmentRepository) {
        return new GetEnrollmentsByUserIdUseCase(enrollmentRepository);
    }

    @Bean
    public EnrollmentApplicationService enrollmentApplicationService(
            GetAllEnrollmentsUseCase getAllEnrollmentsUseCase,
            GetEnrollmentByIdUseCase getEnrollmentByIdUseCase,
            CreateEnrollmentUseCase createEnrollmentUseCase,
            UpdateEnrollmentStatusUseCase updateEnrollmentStatusUseCase,
            GetEnrollmentsByUserIdUseCase getEnrollmentsByUserIdUseCase) {
        return new EnrollmentApplicationService(
                getAllEnrollmentsUseCase,
                getEnrollmentByIdUseCase,
                createEnrollmentUseCase,
                updateEnrollmentStatusUseCase,
                getEnrollmentsByUserIdUseCase);
    }
}
