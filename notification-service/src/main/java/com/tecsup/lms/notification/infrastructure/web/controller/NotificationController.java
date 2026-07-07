package com.tecsup.lms.notification.infrastructure.web.controller;

import com.tecsup.lms.notification.application.service.NotificationApplicationService;
import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.web.dto.NotificationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

    private final NotificationApplicationService notificationApplicationService;

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAllNotifications() {
        log.info("REST request to get all notifications");
        List<Notification> notifications = notificationApplicationService.getAllNotifications();
        List<NotificationResponse> response = notifications.stream()
                .map(n -> NotificationResponse.builder()
                        .id(n.getId())
                        .userId(n.getUserId())
                        .message(n.getMessage())
                        .sent(n.getSent())
                        .createdAt(n.getCreatedAt())
                        .build())
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Notification Service running!");
    }
}
