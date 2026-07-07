package com.tecsup.lms.notification.infrastructure.config;

import com.tecsup.lms.notification.application.service.NotificationApplicationService;
import com.tecsup.lms.notification.application.usecase.GetAllNotificationsUseCase;
import com.tecsup.lms.notification.application.usecase.SaveNotificationUseCase;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfig {

    @Bean
    public SaveNotificationUseCase saveNotificationUseCase(NotificationRepository notificationRepository) {
        return new SaveNotificationUseCase(notificationRepository);
    }

    @Bean
    public GetAllNotificationsUseCase getAllNotificationsUseCase(NotificationRepository notificationRepository) {
        return new GetAllNotificationsUseCase(notificationRepository);
    }

    @Bean
    public NotificationApplicationService notificationApplicationService(
            GetAllNotificationsUseCase getAllNotificationsUseCase,
            SaveNotificationUseCase saveNotificationUseCase) {
        return new NotificationApplicationService(getAllNotificationsUseCase, saveNotificationUseCase);
    }
}


