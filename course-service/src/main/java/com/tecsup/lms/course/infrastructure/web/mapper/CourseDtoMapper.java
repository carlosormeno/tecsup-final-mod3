package com.tecsup.lms.course.infrastructure.web.mapper;

import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.infrastructure.web.dto.CreateCourseRequest;
import com.tecsup.lms.course.infrastructure.web.dto.CourseResponse;
import com.tecsup.lms.course.infrastructure.web.dto.UpdateCourseRequest;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseDtoMapper {

    Course toDomain(CreateCourseRequest request);

    Course toDomain(UpdateCourseRequest request);

    CourseResponse toResponse(Course course);

    List<CourseResponse> toResponseList(List<Course> courses);
}
