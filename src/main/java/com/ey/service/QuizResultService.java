package com.ey.service;

import com.ey.dto.QuizResultResponse;
import com.ey.dto.QuizSubmissionRequest;

public interface QuizResultService {
    QuizResultResponse evaluateAndSaveResult(QuizSubmissionRequest request);
    QuizResultResponse getResultForStudent(Long studentId, Long quizId);
}
