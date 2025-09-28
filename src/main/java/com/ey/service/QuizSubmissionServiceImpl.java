package com.ey.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.dto.QuizSubmissionDto;
import com.ey.entity.QuizSubmission;
import com.ey.entity.User;
import com.ey.entity.QuizQuestion;
import com.ey.repository.QuizSubmissionRepository;
import com.ey.repository.UserRepository;
import com.ey.repository.QuizQuestionRepository;
import com.ey.service.QuizSubmissionService;

@Service
public class QuizSubmissionServiceImpl implements QuizSubmissionService {

    @Autowired
    private QuizSubmissionRepository submissionRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private QuizQuestionRepository questionRepo;

    private QuizSubmissionDto toDto(QuizSubmission submission) {
        return new QuizSubmissionDto(
            submission.getId(),
            submission.getScore(),
            submission.getSubmittedAt(),
            submission.getStudent().getId(),
            submission.getQuizqId().getId()
        );
    }

    private QuizSubmission toEntity(QuizSubmissionDto dto) {
        User student = userRepo.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        QuizQuestion question = questionRepo.findById(dto.getQuizqid())
                .orElseThrow(() -> new RuntimeException("Quiz Question not found"));

        return new QuizSubmission(
            dto.getId(),
            dto.getScore(),
            dto.getSubmittedAt() != null ? dto.getSubmittedAt() : LocalDateTime.now(),
            student,
            question
        );
    }

    @Override
    public QuizSubmissionDto saveSubmission(QuizSubmissionDto dto) {
        QuizSubmission saved = submissionRepo.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public QuizSubmissionDto getSubmissionById(Long id) {
        return submissionRepo.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }

    @Override
    public List<QuizSubmissionDto> getAllSubmissions() {
        return submissionRepo.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteSubmission(Long id) {
        submissionRepo.deleteById(id);
    }
}



