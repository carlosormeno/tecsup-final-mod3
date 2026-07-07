package com.tecsup.lms.course.infrastructure.config;

import com.tecsup.lms.common.event.KafkaEventPublisher;
import com.tecsup.lms.course.application.service.CourseApplicationService;
import com.tecsup.lms.course.application.usecase.*;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeanConfig {

    @Bean
    public GetAllCoursesUseCase getAllCoursesUseCase(CourseRepository courseRepository) {
        return new GetAllCoursesUseCase(courseRepository);
    }

    @Bean
    public GetCourseByIdUseCase getCourseByIdUseCase(CourseRepository courseRepository) {
        return new GetCourseByIdUseCase(courseRepository);
    }

    @Bean
    public CreateCourseUseCase createCourseUseCase(CourseRepository courseRepository) {
        return new CreateCourseUseCase(courseRepository);
    }

    @Bean
    public UpdateCourseUseCase updateCourseUseCase(CourseRepository courseRepository) {
        return new UpdateCourseUseCase(courseRepository);
    }

    @Bean
    public DeleteCourseUseCase deleteCourseUseCase(CourseRepository courseRepository) {
        return new DeleteCourseUseCase(courseRepository);
    }

    @Bean
    public PublishCourseUseCase publishCourseUseCase(CourseRepository courseRepository,
                                                     KafkaEventPublisher kafkaEventPublisher) {
        return new PublishCourseUseCase(courseRepository, kafkaEventPublisher);
    }

    @Bean
    public CourseApplicationService courseApplicationService(
            GetAllCoursesUseCase getAllCoursesUseCase,
            GetCourseByIdUseCase getCourseByIdUseCase,
            CreateCourseUseCase createCourseUseCase,
            UpdateCourseUseCase updateCourseUseCase,
            DeleteCourseUseCase deleteCourseUseCase,
            PublishCourseUseCase publishCourseUseCase) {
        return new CourseApplicationService(
                getAllCoursesUseCase,
                getCourseByIdUseCase,
                createCourseUseCase,
                updateCourseUseCase,
                deleteCourseUseCase,
                publishCourseUseCase);
    }
}
