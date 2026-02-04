package com.trivuna.api.controller;

import com.trivuna.api.dto.response.CourseResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.service.CourseQueryService;
import com.trivuna.domain.model.Course;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador para la información de los cursos.
 */
@Slf4j
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name = "Cursos", description = "Endpoints privados para la información de cursos")
@SecurityRequirement(name = "Bearer Authentication")
public class CourseController {

    private final CourseQueryService courseQueryService;
    private final ResponseMapper mapper;

    /**
     * Obtiene todos los cursos registrados.
     */
    @GetMapping
    @Operation(summary = "Obtener todos los cursos", description = "Devuelve todos los cursos sin paginación")
    public ResponseEntity<List<CourseResponse>> getAllCourses() {
        log.info("Get all courses");
        List<Course> courses = courseQueryService.getAllCourses();
        List<CourseResponse> response = courses.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
}
