package com.tecsup.lms.course.infrastructure.persistence.mapper;

import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.infrastructure.persistence.entity.CourseEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * Mapper entre entidades JPA y modelo de dominio usando MapStruct
 */
@Mapper(componentModel = "spring")
public interface CoursePersistenceMapper {
    
    /**
     * Convierte CourseEntity a Course de dominio
     */
    Course toDomain(CourseEntity entity);
    
    /**
     * Convierte Course de dominio a CourseEntity
     */
    CourseEntity toEntity(Course course);
    
    /**
     * Convierte lista de CourseEntity a lista de Course
     */
    List<Course> toDomainList(List<CourseEntity> entities);
}
