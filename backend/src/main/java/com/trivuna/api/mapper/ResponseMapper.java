package com.trivuna.api.mapper;

import com.trivuna.api.dto.response.*;
import com.trivuna.domain.model.*;
import org.springframework.stereotype.Component;

@Component
public class ResponseMapper {

    public UserResponse toResponse(User user) {
        if (user == null)
            return null;
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .avatarUrl(user.getAvatarUrl())
                .name(user.getName())
                .surname1(user.getSurname1())
                .surname2(user.getSurname2())
                .createDate(user.getCreateDate())
                .score(user.getScore())
                .roleName(user.getRole() != null ? user.getRole().getName() : null)
                .courseId(user.getCourse() != null ? user.getCourse().getId() : null)
                .courseName(user.getCourse() != null ? user.getCourse().getName() : null)
                .build();
    }

    public QuestionResponse toResponse(Question question) {
        if (question == null)
            return null;
        return QuestionResponse.builder()
                .id(question.getId())
                .questionText(question.getQuestionText())
                .incorrectAnswer1(question.getIncorrectAnswer1())
                .incorrectAnswer2(question.getIncorrectAnswer2())
                .incorrectAnswer3(question.getIncorrectAnswer3())
                .correctAnswer(question.getCorrectAnswer())
                .isApproved(question.getIsApproved())
                .categoryId(question.getCategory() != null ? question.getCategory().getId() : null)
                .categoryName(question.getCategory() != null ? question.getCategory().getName() : null)
                .createdById(question.getCreatedBy() != null ? question.getCreatedBy().getId() : null)
                .createdByUsername(question.getCreatedBy() != null ? question.getCreatedBy().getUsername() : null)
                .build();
    }

    public AnswerResponse toResponse(Answer answer) {
        if (answer == null)
            return null;
        return AnswerResponse.builder()
                .userId(answer.getUserId())
                .questionId(answer.getQuestionId())
                .selectedAnswer(answer.getSelectedAnswer())
                .isCorrect(answer.getIsCorrect())
                .createDate(answer.getCreateDate())
                .build();
    }

    public CourseResponse toResponse(Course course) {
        if (course == null)
            return null;
        return CourseResponse.builder()
                .id(course.getId())
                .name(course.getName())
                .score(course.getScore())
                .build();
    }
}
