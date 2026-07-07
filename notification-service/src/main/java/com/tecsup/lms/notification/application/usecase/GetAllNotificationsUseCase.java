package com.tecsup.lms.notification.application.usecase;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class GetAllNotificationsUseCase {

    private final NotificationRepository notificationRepository;

    public List<Notification> execute() {
        return notificationRepository.findAll();
    }
}
