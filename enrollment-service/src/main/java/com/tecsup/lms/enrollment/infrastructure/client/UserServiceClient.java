package com.tecsup.lms.enrollment.infrastructure.client;

import com.tecsup.lms.enrollment.domain.port.UserValidationPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserServiceClient implements UserValidationPort {

    private final RestTemplate restTemplate;

    @Value("${user.service.url}")
    private String userServiceUrl;

    @Override
    public boolean existsById(Long userId) {
        try {
            restTemplate.getForObject(userServiceUrl + "/api/users/" + userId, Object.class);
            return true;
        } catch (HttpClientErrorException.NotFound e) {
            log.warn("User not found: {}", userId);
            return false;
        } catch (Exception e) {
            log.error("Error calling user-service: {}", e.getMessage());
            throw new RuntimeException("user-service unavailable");
        }
    }
}
