package com.trivuna.infrastructure.persistence.adapter;

import com.trivuna.domain.model.Course;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import com.trivuna.infrastructure.persistence.mapper.EntityMapper;
import com.trivuna.infrastructure.persistence.repository.CourseJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepositoryPort {

    private final CourseJpaRepository jpaRepository;
    private final EntityMapper mapper;

    @Override
    public List<Course> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Course> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public void incrementScore(Long courseId) {
        jpaRepository.incrementScore(courseId);
    }
}
