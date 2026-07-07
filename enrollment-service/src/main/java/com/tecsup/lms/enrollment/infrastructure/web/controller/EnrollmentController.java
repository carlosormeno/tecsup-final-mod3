package com.tecsup.lms.enrollment.infrastructure.web.controller;

import com.tecsup.lms.enrollment.application.service.EnrollmentApplicationService;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.infrastructure.web.dto.CreateEnrollmentRequest;
import com.tecsup.lms.enrollment.infrastructure.web.dto.EnrollmentResponse;
import com.tecsup.lms.enrollment.infrastructure.web.mapper.EnrollmentDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@Slf4j
public class EnrollmentController {

    private final EnrollmentApplicationService enrollmentApplicationService;
    private final EnrollmentDtoMapper enrollmentDtoMapper;

    @GetMapping
    public ResponseEntity<List<EnrollmentResponse>> getAllEnrollments(
            @RequestParam(required = false) Long userId) {
        log.info("REST request to get enrollments. Filter by userId: {}", userId);
        List<Enrollment> enrollments;
        if (userId != null) {
            enrollments = enrollmentApplicationService.getEnrollmentsByUserId(userId);
        } else {
            enrollments = enrollmentApplicationService.getAllEnrollments();
        }
        return ResponseEntity.ok(enrollmentDtoMapper.toResponseList(enrollments));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> getEnrollmentById(@PathVariable Long id) {
        log.info("REST request to get enrollment by id: {}", id);
        Enrollment enrollment = enrollmentApplicationService.getEnrollmentById(id);
        return ResponseEntity.ok(enrollmentDtoMapper.toResponse(enrollment));
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponse> createEnrollment(
            @Valid @RequestBody CreateEnrollmentRequest request) {
        log.info("REST request to create enrollment for userId={} courseId={}",
                request.getUserId(), request.getCourseId());
        Enrollment enrollment = enrollmentApplicationService
                .createEnrollment(request.getUserId(), request.getCourseId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(enrollmentDtoMapper.toResponse(enrollment));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Enrollment Service running!");
    }
}
