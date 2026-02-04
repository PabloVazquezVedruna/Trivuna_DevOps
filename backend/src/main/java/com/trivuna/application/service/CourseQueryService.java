package com.trivuna.application.service;

import com.trivuna.domain.model.Course;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio encargado de las operaciones de consulta de los cursos.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CourseQueryService {

    private final CourseRepositoryPort courseRepository;

    /**
     * Obtiene la lista de todos los cursos disponibles.
     */
    public List<Course> getAllCourses() {
        log.debug("Fetching all courses");
        return courseRepository.findAll();
    }
}
