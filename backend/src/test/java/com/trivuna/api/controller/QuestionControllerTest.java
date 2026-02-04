package com.trivuna.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.trivuna.api.dto.response.QuestionResponse;
import com.trivuna.api.mapper.ResponseMapper;
import com.trivuna.application.dto.CreateQuestionsCommand;
import com.trivuna.application.service.QuestionCommandService;
import com.trivuna.application.service.QuestionQueryService;
import com.trivuna.domain.model.Question;
import com.trivuna.infrastructure.security.JwtAuthenticationFilter;
import com.trivuna.infrastructure.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.trivuna.application.dto.CreateQuestionCommand;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.boot.autoconfigure.data.web.SpringDataWebAutoConfiguration;
import org.springframework.context.annotation.Import;

@WebMvcTest(QuestionController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(SpringDataWebAutoConfiguration.class)
class QuestionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private QuestionCommandService questionCommandService;

    @MockBean
    private QuestionQueryService questionQueryService;

    @MockBean
    private ResponseMapper responseMapper;

    @MockBean
    private JwtService jwtService;

    @MockBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @MockBean
    private UserDetailsService userDetailsService;

    @Test
    @WithMockUser(roles = "ADMIN")
    void createQuestions_ShouldReturnCreated() throws Exception {
        CreateQuestionCommand q1 = new CreateQuestionCommand();
        q1.setQuestionText("Q1");
        q1.setCorrectAnswer("A");
        q1.setIncorrectAnswer1("B");
        q1.setIncorrectAnswer2("C");
        q1.setIncorrectAnswer3("D");
        q1.setCategoryId(1L);

        CreateQuestionsCommand command = new CreateQuestionsCommand();
        command.setQuestions(List.of(q1));

        when(questionCommandService.createQuestions(any(), anyLong())).thenReturn(List.of());

        mockMvc.perform(post("/api/questions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(command))
                .principal(new UsernamePasswordAuthenticationToken(99L, null)))
                .andExpect(status().isCreated());
    }

    @Test
    void getQuestionById_ShouldReturnOk() throws Exception {
        Question q = Question.builder().id(1L).build();
        when(questionQueryService.getQuestionById(1L)).thenReturn(q);
        when(responseMapper.toResponse(q)).thenReturn(new QuestionResponse());

        mockMvc.perform(get("/api/questions/1"))
                .andExpect(status().isOk());
    }
}
