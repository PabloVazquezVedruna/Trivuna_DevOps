package com.trivuna.infrastructure.persistence.repository;

import com.trivuna.infrastructure.persistence.entity.QuestionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionJpaRepository extends JpaRepository<QuestionEntity, Long> {

    Page<QuestionEntity> findByCategoryId(Long categoryId, Pageable pageable);

    @Query("SELECT q FROM QuestionEntity q WHERE q.category.id = :categoryId " +
            "AND q.id NOT IN (SELECT a.questionId FROM AnswerEntity a WHERE a.userId = :userId)")
    Page<QuestionEntity> findUnansweredByUserAndCategory(
            @Param("userId") Long userId,
            @Param("categoryId") Long categoryId,
            Pageable pageable);
}
