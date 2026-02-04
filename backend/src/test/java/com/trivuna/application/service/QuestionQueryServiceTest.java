package com.trivuna.application.service;

import com.trivuna.domain.exception.QuestionNotFoundException;
import com.trivuna.domain.model.Question;
import com.trivuna.domain.port.out.QuestionRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class QuestionQueryServiceTest {

    @Mock
    private QuestionRepositoryPort questionRepository;

    @InjectMocks
    private QuestionQueryService questionQueryService;

    @Test
    void getAllQuestions_ShouldReturnPaginatedResults() {
        // Arrange
        Pageable pageable = PageRequest.of(0, 10);
        Question q = Question.builder().id(1L).questionText("Test").build();
        Page<Question> page = new PageImpl<>(List.of(q));

        when(questionRepository.findAll(pageable)).thenReturn(page);

        // Act
        Page<Question> result = questionQueryService.getAllQuestions(pageable);

        // Assert
        assertNotNull(result);
    }

    @Test
    void getQuestionsByCategory_ShouldReturnResults() {
        Pageable pageable = PageRequest.of(0, 10);
        when(questionRepository.findByCategoryId(1L, pageable)).thenReturn(Page.empty());
        Page<Question> result = questionQueryService.getQuestionsByCategory(1L, pageable);
        assertNotNull(result);
    }

    @Test
    void getUnansweredQuestionsByCategory_ShouldReturnResults() {
        Pageable pageable = PageRequest.of(0, 10);
        when(questionRepository.findUnansweredByUserAndCategory(1L, 1L, pageable)).thenReturn(Page.empty());
        Page<Question> result = questionQueryService.getUnansweredQuestionsByCategory(1L, 1L, pageable);
        assertNotNull(result);
    }

    @Test
    void getQuestionById_ShouldReturnQuestion() {
        Question q = Question.builder().id(1L).build();
        when(questionRepository.findById(1L)).thenReturn(Optional.of(q));
        Question result = questionQueryService.getQuestionById(1L);
        assertEquals(1L, result.getId());
    }

    @Test
    void getQuestionById_NotFound_ShouldThrowException() {
        when(questionRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(QuestionNotFoundException.class, () -> questionQueryService.getQuestionById(1L));
    }
}
