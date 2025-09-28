package com.ey.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ey.entity.QuizSubmission;

public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {
}


