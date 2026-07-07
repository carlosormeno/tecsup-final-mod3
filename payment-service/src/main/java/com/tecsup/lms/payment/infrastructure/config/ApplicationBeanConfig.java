package com.tecsup.lms.payment.infrastructure.config;

import com.tecsup.lms.common.event.KafkaEventPublisher;
import com.tecsup.lms.payment.application.service.PaymentApplicationService;
import com.tecsup.lms.payment.application.usecase.GetAllPaymentsUseCase;
import com.tecsup.lms.payment.application.usecase.ProcessPaymentUseCase;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;
import com.tecsup.lms.payment.application.usecase.GetPaymentByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfig {

    @Bean
    public GetAllPaymentsUseCase getAllPaymentsUseCase(PaymentRepository paymentRepository) {
        return new GetAllPaymentsUseCase(paymentRepository);
    }

    @Bean
    public ProcessPaymentUseCase processPaymentUseCase(PaymentRepository paymentRepository,
                                                       KafkaEventPublisher kafkaEventPublisher) {
        return new ProcessPaymentUseCase(paymentRepository, kafkaEventPublisher);
    }

    @Bean
    public GetPaymentByIdUseCase getPaymentByIdUseCase(PaymentRepository paymentRepository) {
        return new GetPaymentByIdUseCase(paymentRepository);
    }

    @Bean
    public PaymentApplicationService paymentApplicationService(
            GetAllPaymentsUseCase getAllPaymentsUseCase,
            ProcessPaymentUseCase processPaymentUseCase,
            GetPaymentByIdUseCase getPaymentByIdUseCase) {
        return new PaymentApplicationService(getAllPaymentsUseCase, processPaymentUseCase, getPaymentByIdUseCase);
    }
}
