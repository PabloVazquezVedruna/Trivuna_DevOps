package com.trivuna.application.service;

import com.trivuna.domain.model.Course;
import com.trivuna.domain.port.out.CourseRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseQueryServiceTest {

    @Mock
    private CourseRepositoryPort courseRepository;

    @InjectMocks
    private CourseQueryService courseQueryService;

    @Test
    void getAllCourses_ShouldReturnListOrderedByScoreDesc() {
        // Arrange
        Course c1 = Course.builder().id(1L).score(10).build();
        Course c2 = Course.builder().id(2L).score(20).build();
        when(courseRepository.findAll()).thenReturn(List.of(c2, c1));

        // Act
        List<Course> result = courseQueryService.getAllCourses();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(20, result.get(0).getScore());
    }
}
