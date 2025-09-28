package com.ey.service;

import java.util.List;
import com.ey.dto.QuizSubmissionDto;

public interface QuizSubmissionService {
    QuizSubmissionDto saveSubmission(QuizSubmissionDto dto);
    QuizSubmissionDto getSubmissionById(Long id);
    List<QuizSubmissionDto> getAllSubmissions();
    void deleteSubmission(Long id);
}


