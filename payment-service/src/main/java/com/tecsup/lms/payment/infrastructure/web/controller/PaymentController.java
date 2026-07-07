package com.tecsup.lms.payment.infrastructure.web.controller;

import com.tecsup.lms.payment.application.service.PaymentApplicationService;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.infrastructure.web.dto.CreatePaymentRequest;
import com.tecsup.lms.payment.infrastructure.web.dto.PaymentResponse;
import com.tecsup.lms.payment.infrastructure.web.mapper.PaymentDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentApplicationService paymentApplicationService;
    private final PaymentDtoMapper paymentDtoMapper;

    @GetMapping
    public ResponseEntity<List<PaymentResponse>> getAllPayments() {
        log.info("REST request to get all payments");
        List<Payment> payments = paymentApplicationService.getAllPayments();
        return ResponseEntity.ok(paymentDtoMapper.toResponseList(payments));
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(
            @Valid @RequestBody CreatePaymentRequest request) {
        log.info("REST request to process payment enrollmentId={} amount={}",
                request.getEnrollmentId(), request.getAmount());
        Payment payment = paymentApplicationService.processPayment(
                request.getEnrollmentId(),
                request.getUserId(),
                request.getAmount());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentDtoMapper.toResponse(payment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id) {
        log.info("REST request to get payment by id: {}", id);
        Payment payment = paymentApplicationService.getPaymentById(id);
        return ResponseEntity.ok(paymentDtoMapper.toResponse(payment));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Payment Service running!");
    }
}
