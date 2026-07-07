package com.tecsup.lms.course.application.usecase;

import com.tecsup.lms.common.event.CoursePublishedEvent;
import com.tecsup.lms.common.event.KafkaEventPublisher;
import com.tecsup.lms.course.domain.exception.CourseNotFoundException;
import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class PublishCourseUseCase {

    private final CourseRepository courseRepository;
    private final KafkaEventPublisher eventPublisher;

    public Course execute(Long id) {
        log.debug("Executing PublishCourseUseCase for id: {}", id);

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        course.setPublished(true);
        Course savedCourse = courseRepository.save(course);

        CoursePublishedEvent event = new CoursePublishedEvent(String.valueOf(savedCourse.getId()), savedCourse.getTitle());
        eventPublisher.publish(event);
        log.info("Curso publicado y evento enviado para el id: {}", savedCourse.getId());

        return savedCourse;
    }
}
