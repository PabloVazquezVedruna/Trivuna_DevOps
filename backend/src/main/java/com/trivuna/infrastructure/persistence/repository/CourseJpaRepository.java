package com.trivuna.infrastructure.persistence.repository;

import com.trivuna.infrastructure.persistence.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseJpaRepository extends JpaRepository<CourseEntity, Long> {

    @Modifying
    @Query("UPDATE CourseEntity c SET c.score = c.score + 1 WHERE c.id = :courseId")
    void incrementScore(@Param("courseId") Long courseId);
}
