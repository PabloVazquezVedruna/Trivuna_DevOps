package com.trivuna.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "questions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long id;

    @Column(name = "question_text", nullable = false, columnDefinition = "LONGTEXT")
    private String questionText;

    @Column(name = "incorrect_answer1", nullable = false)
    private String incorrectAnswer1;

    @Column(name = "incorrect_answer2", nullable = false)
    private String incorrectAnswer2;

    @Column(name = "incorrect_answer3", nullable = false)
    private String incorrectAnswer3;

    @Column(name = "respuesta_correcta", nullable = false)
    private String correctAnswer;

    @Column(name = "is_approved", nullable = false)
    private Boolean isApproved;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categories_category_id", nullable = false)
    private CategoryEntity category;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "users_user_id", nullable = false)
    private UserEntity createdBy;
}
