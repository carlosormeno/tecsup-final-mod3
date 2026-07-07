package com.tecsup.lms.enrollment.infrastructure.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.tecsup.lms.enrollment.domain.port.CourseValidationPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
@Slf4j
public class CourseServiceClient implements CourseValidationPort {

    private final RestTemplate restTemplate;

    @Value("${course.service.url}")
    private String courseServiceUrl;

    @Override
    public boolean existsAndIsPublished(Long courseId) {
        try {
            JsonNode course = restTemplate.getForObject(
                    courseServiceUrl + "/api/courses/" + courseId, JsonNode.class);
            if (course == null) return false;
            return course.path("published").asBoolean(false);
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("Course not found: {}", courseId);
            return false;
        } catch (Exception e) {
            log.error("Error calling course-service: {}", e.getMessage());
            throw new RuntimeException("course-service unavailable");
        }
    }
}
