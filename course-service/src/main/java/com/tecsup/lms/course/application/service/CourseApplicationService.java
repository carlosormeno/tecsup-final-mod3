package com.tecsup.lms.course.application.service;

import com.tecsup.lms.course.application.usecase.*;
import com.tecsup.lms.course.domain.model.Course;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class CourseApplicationService {

    private final GetAllCoursesUseCase getAllCoursesUseCase;
    private final GetCourseByIdUseCase getCourseByIdUseCase;
    private final CreateCourseUseCase createCourseUseCase;
    private final UpdateCourseUseCase updateCourseUseCase;
    private final DeleteCourseUseCase deleteCourseUseCase;
    private final PublishCourseUseCase publishCourseUseCase;

    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return getAllCoursesUseCase.execute();
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return getCourseByIdUseCase.execute(id);
    }

    @Transactional
    public Course createCourse(Course course) {
        return createCourseUseCase.execute(course);
    }

    @Transactional
    public Course updateCourse(Long id, Course course) {
        return updateCourseUseCase.execute(id, course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        deleteCourseUseCase.execute(id);
    }

    @Transactional
    public Course publishCourse(Long id) {
        return publishCourseUseCase.execute(id);
    }
}
