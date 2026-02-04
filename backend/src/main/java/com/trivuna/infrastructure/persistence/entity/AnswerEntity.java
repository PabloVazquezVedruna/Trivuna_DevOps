package com.trivuna.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "users_answers_questions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@IdClass(AnswerEntity.AnswerId.class)
public class AnswerEntity {

    @Id
    @Column(name = "users_user_id")
    private Long userId;

    @Id
    @Column(name = "questions_question_id")
    private Long questionId;

    @Column(name = "create_date", nullable = false)
    private LocalDateTime createDate;

    @Column(name = "selected_answer", length = 45)
    private String selectedAnswer;

    @Column(name = "is_correct")
    private Boolean isCorrect;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_user_id", insertable = false, updatable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "questions_question_id", insertable = false, updatable = false)
    private QuestionEntity question;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AnswerId implements Serializable {
        private Long userId;
        private Long questionId;
    }
}
