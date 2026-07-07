package com.tecsup.lms.course.application.usecase;

import com.tecsup.lms.course.domain.exception.CourseNotFoundException;
import com.tecsup.lms.course.domain.exception.InvalidCourseDataException;
import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class UpdateCourseUseCase {

    private final CourseRepository courseRepository;

    public Course execute(Long id, Course courseDetails) {
        log.debug("Executing UpdateCourseUseCase for id: {}", id);

        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        if (!courseDetails.isValid()) {
            throw new InvalidCourseDataException("Invalid course data. Title is required.");
        }

        existingCourse.setTitle(courseDetails.getTitle());
        existingCourse.setDescription(courseDetails.getDescription());

        Course updatedCourse = courseRepository.save(existingCourse);
        log.info("Course updated successfully with id: {}", updatedCourse.getId());

        return updatedCourse;
    }
}
