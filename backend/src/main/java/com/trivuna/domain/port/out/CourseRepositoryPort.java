package com.trivuna.domain.port.out;

import com.trivuna.domain.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepositoryPort {
    List<Course> findAll();

    Optional<Course> findById(Long id);

    void incrementScore(Long courseId);
}
