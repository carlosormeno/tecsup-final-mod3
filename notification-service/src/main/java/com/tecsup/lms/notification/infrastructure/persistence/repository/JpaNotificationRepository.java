package com.tecsup.lms.notification.infrastructure.persistence.repository;

import com.tecsup.lms.notification.infrastructure.persistence.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaNotificationRepository extends JpaRepository<NotificationEntity, Long> {
}
