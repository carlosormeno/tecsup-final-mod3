package com.tecsup.lms.course.infrastructure.web.controller;

import com.tecsup.lms.course.application.service.CourseApplicationService;
import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.infrastructure.web.dto.CourseResponse;
import com.tecsup.lms.course.infrastructure.web.dto.CreateCourseRequest;
import com.tecsup.lms.course.infrastructure.web.dto.UpdateCourseRequest;
import com.tecsup.lms.course.infrastructure.web.mapper.CourseDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseApplicationService courseApplicationService;
    private final CourseDtoMapper courseDtoMapper;

    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {
        log.info("REST request to get all courses");
        List<Course> courses = courseApplicationService.getAllCourses();
        return ResponseEntity.ok(courseDtoMapper.toResponseList(courses));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourseById(@PathVariable Long id) {
        log.info("REST request to get course by id: {}", id);
        Course course = courseApplicationService.getCourseById(id);
        return ResponseEntity.ok(courseDtoMapper.toResponse(course));
    }

    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        log.info("REST request to create course: {}", request.getTitle());
        Course course = courseDtoMapper.toDomain(request);
        Course createdCourse = courseApplicationService.createCourse(course);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseDtoMapper.toResponse(createdCourse));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCourseRequest request) {
        log.info("REST request to update course with id: {}", id);
        Course course = courseDtoMapper.toDomain(request);
        Course updatedCourse = courseApplicationService.updateCourse(id, course);
        return ResponseEntity.ok(courseDtoMapper.toResponse(updatedCourse));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        log.info("REST request to delete course with id: {}", id);
        courseApplicationService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<CourseResponse> publishCourse(@PathVariable Long id) {
        log.info("REST request to publish course with id: {}", id);
        Course publishedCourse = courseApplicationService.publishCourse(id);
        return ResponseEntity.ok(courseDtoMapper.toResponse(publishedCourse));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Course Service running!");
    }
}
