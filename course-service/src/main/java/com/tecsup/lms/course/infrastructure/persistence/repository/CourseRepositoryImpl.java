package com.tecsup.lms.course.infrastructure.persistence.repository;

import com.tecsup.lms.course.domain.model.Course;
import com.tecsup.lms.course.domain.repository.CourseRepository;
import com.tecsup.lms.course.infrastructure.persistence.entity.CourseEntity;
import com.tecsup.lms.course.infrastructure.persistence.mapper.CoursePersistenceMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Slf4j
public class CourseRepositoryImpl implements CourseRepository {

    private final JpaCourseRepository jpaCourseRepository;
    private final CoursePersistenceMapper mapper;

    @Override
    public List<Course> findAll() {
        log.debug("Finding all courses");
        return mapper.toDomainList(jpaCourseRepository.findAll());
    }

    @Override
    public Optional<Course> findById(Long id) {
        log.debug("Finding course by id: {}", id);
        return jpaCourseRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Course save(Course course) {
        log.debug("Saving course: {}", course.getTitle());
        CourseEntity entity = mapper.toEntity(course);
        CourseEntity savedEntity = jpaCourseRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        log.debug("Deleting course by id: {}", id);
        jpaCourseRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        log.debug("Checking if course exists: {}", id);
        return jpaCourseRepository.existsById(id);
    }
}
