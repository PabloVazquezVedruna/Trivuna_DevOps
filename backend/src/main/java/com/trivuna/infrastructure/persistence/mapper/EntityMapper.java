package com.trivuna.infrastructure.persistence.mapper;

import com.trivuna.domain.model.*;
import com.trivuna.infrastructure.persistence.entity.*;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

    // Role mappings
    public Role toDomain(RoleEntity entity) {
        if (entity == null)
            return null;
        return Role.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    public RoleEntity toEntity(Role domain) {
        if (domain == null)
            return null;
        return RoleEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .build();
    }

    // Course mappings
    public Course toDomain(CourseEntity entity) {
        if (entity == null)
            return null;
        return Course.builder()
                .id(entity.getId())
                .name(entity.getName())
                .score(entity.getScore())
                .build();
    }

    public CourseEntity toEntity(Course domain) {
        if (domain == null)
            return null;
        return CourseEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .score(domain.getScore())
                .build();
    }

    // Category mappings
    public Category toDomain(CategoryEntity entity) {
        if (entity == null)
            return null;
        return Category.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }

    public CategoryEntity toEntity(Category domain) {
        if (domain == null)
            return null;
        return CategoryEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .build();
    }

    // User mappings
    public User toDomain(UserEntity entity) {
        if (entity == null)
            return null;
        return User.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .username(entity.getUsername())
                .avatarUrl(entity.getAvatarUrl())
                .name(entity.getName())
                .surname1(entity.getSurname1())
                .surname2(entity.getSurname2())
                .createDate(entity.getCreateDate())
                .score(entity.getScore())
                .role(toDomain(entity.getRole()))
                .course(toDomain(entity.getCourse()))
                .build();
    }

    public UserEntity toEntity(User domain) {
        if (domain == null)
            return null;
        return UserEntity.builder()
                .id(domain.getId())
                .email(domain.getEmail())
                .password(domain.getPassword())
                .username(domain.getUsername())
                .avatarUrl(domain.getAvatarUrl())
                .name(domain.getName())
                .surname1(domain.getSurname1())
                .surname2(domain.getSurname2())
                .createDate(domain.getCreateDate())
                .score(domain.getScore())
                .role(toEntity(domain.getRole()))
                .course(toEntity(domain.getCourse()))
                .build();
    }

    // Question mappings
    public Question toDomain(QuestionEntity entity) {
        if (entity == null)
            return null;
        return Question.builder()
                .id(entity.getId())
                .questionText(entity.getQuestionText())
                .incorrectAnswer1(entity.getIncorrectAnswer1())
                .incorrectAnswer2(entity.getIncorrectAnswer2())
                .incorrectAnswer3(entity.getIncorrectAnswer3())
                .correctAnswer(entity.getCorrectAnswer())
                .isApproved(entity.getIsApproved())
                .category(toDomain(entity.getCategory()))
                .createdBy(toDomain(entity.getCreatedBy()))
                .build();
    }

    public QuestionEntity toEntity(Question domain, CategoryEntity category, UserEntity createdBy) {
        if (domain == null)
            return null;
        return QuestionEntity.builder()
                .id(domain.getId())
                .questionText(domain.getQuestionText())
                .incorrectAnswer1(domain.getIncorrectAnswer1())
                .incorrectAnswer2(domain.getIncorrectAnswer2())
                .incorrectAnswer3(domain.getIncorrectAnswer3())
                .correctAnswer(domain.getCorrectAnswer())
                .isApproved(domain.getIsApproved())
                .category(category)
                .createdBy(createdBy)
                .build();
    }

    // Answer mappings
    public Answer toDomain(AnswerEntity entity) {
        if (entity == null)
            return null;
        return Answer.builder()
                .userId(entity.getUserId())
                .questionId(entity.getQuestionId())
                .createDate(entity.getCreateDate())
                .selectedAnswer(entity.getSelectedAnswer())
                .isCorrect(entity.getIsCorrect())
                .build();
    }

    public AnswerEntity toEntity(Answer domain) {
        if (domain == null)
            return null;
        return AnswerEntity.builder()
                .userId(domain.getUserId())
                .questionId(domain.getQuestionId())
                .createDate(domain.getCreateDate())
                .selectedAnswer(domain.getSelectedAnswer())
                .isCorrect(domain.getIsCorrect())
                .build();
    }
}
