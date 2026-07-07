package com.tecsup.lms.course.application.usecase;

import com.tecsup.lms.course.domain.exception.InvalidCourseDataException;
import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class CreateCourseUseCase {

    private final CourseRepository courseRepository;

    public Course execute(Course course) {
        log.debug("Executing CreateCourseUseCase for course: {}", course.getTitle());

        if (!course.isValid()) {
            throw new InvalidCourseDataException("Invalid course data. Title is required.");
        }

        Course savedCourse = courseRepository.save(course);
        log.info("Course created successfully with id: {}", savedCourse.getId());

        return savedCourse;
    }
}
