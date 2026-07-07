package com.tecsup.lms.notification.infrastructure.persistence.mapper;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.persistence.entity.NotificationEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * Mapper for Notification JPA entities and domain models.
 */
@Mapper(componentModel = "spring")
public interface NotificationPersistenceMapper {

    Notification toDomain(NotificationEntity entity);

    NotificationEntity toEntity(Notification notification);

    List<Notification> toDomainList(List<NotificationEntity> entities);
}

