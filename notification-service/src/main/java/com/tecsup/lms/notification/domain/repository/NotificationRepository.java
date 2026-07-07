package com.tecsup.lms.notification.domain.repository;

import com.tecsup.lms.notification.domain.model.Notification;

import java.util.List;

public interface NotificationRepository {

    List<Notification> findAll();

    Notification save(Notification notification);
}
