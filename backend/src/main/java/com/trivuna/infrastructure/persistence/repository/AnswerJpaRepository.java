package com.trivuna.infrastructure.persistence.repository;

import com.trivuna.infrastructure.persistence.entity.AnswerEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnswerJpaRepository extends JpaRepository<AnswerEntity, AnswerEntity.AnswerId> {
    Optional<AnswerEntity> findByUserIdAndQuestionId(Long userId, Long questionId);

    boolean existsByUserIdAndQuestionId(Long userId, Long questionId);

    Page<AnswerEntity> findByUserId(Long userId, Pageable pageable);
}
