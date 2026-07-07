package com.tecsup.lms.notification.application.service;

import com.tecsup.lms.notification.application.usecase.GetAllNotificationsUseCase;
import com.tecsup.lms.notification.application.usecase.SaveNotificationUseCase;
import com.tecsup.lms.notification.domain.model.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class NotificationApplicationService {

    private final GetAllNotificationsUseCase getAllNotificationsUseCase;
    private final SaveNotificationUseCase saveNotificationUseCase;

    @Transactional(readOnly = true)
    public List<Notification> getAllNotifications() {
        return getAllNotificationsUseCase.execute();
    }

    @Transactional
    public Notification save(Notification notification) {
        return saveNotificationUseCase.execute(notification);
    }
}
