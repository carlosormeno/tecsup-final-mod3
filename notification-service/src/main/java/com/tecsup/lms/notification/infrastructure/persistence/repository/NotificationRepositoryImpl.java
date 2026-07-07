package com.tecsup.lms.notification.infrastructure.persistence.repository;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import com.tecsup.lms.notification.infrastructure.persistence.entity.NotificationEntity;
import com.tecsup.lms.notification.infrastructure.persistence.mapper.NotificationPersistenceMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
@Slf4j
public class NotificationRepositoryImpl implements NotificationRepository {

    private final JpaNotificationRepository jpaNotificationRepository;
    private final NotificationPersistenceMapper mapper;

    @Override
    public List<Notification> findAll() {
        log.debug("Finding all notifications");
        return mapper.toDomainList(jpaNotificationRepository.findAll());
    }

    @Override
    public Notification save(Notification notification) {
        log.debug("Saving notification for userId: {}", notification.getUserId());
        NotificationEntity entity = mapper.toEntity(notification);
        NotificationEntity saved = jpaNotificationRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
