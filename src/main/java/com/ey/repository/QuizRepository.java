package com.ey.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ey.entity.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByTeacherId(Long teacherId);
}
