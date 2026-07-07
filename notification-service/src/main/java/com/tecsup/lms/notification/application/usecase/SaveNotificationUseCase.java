package com.tecsup.lms.notification.application.usecase;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class SaveNotificationUseCase {

    private final NotificationRepository notificationRepository;

    public Notification execute(Notification notification) {
        Notification saved = notificationRepository.save(notification);
        log.info("Notificación guardada con id: {} para userId: {}", saved.getId(), saved.getUserId());
        return saved;
    }
}
