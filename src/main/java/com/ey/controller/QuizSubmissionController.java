package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ey.dto.QuizSubmissionDto;
import com.ey.service.QuizSubmissionService;

@RestController
@RequestMapping("/api/submissions")
public class QuizSubmissionController {

    @Autowired
    private QuizSubmissionService submissionService;

    @PostMapping
    public ResponseEntity<QuizSubmissionDto> createSubmission(@RequestBody QuizSubmissionDto dto) {
        return ResponseEntity.ok(submissionService.saveSubmission(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizSubmissionDto> getSubmission(@PathVariable Long id) {
        return ResponseEntity.ok(submissionService.getSubmissionById(id));
    }

    @GetMapping
    public ResponseEntity<List<QuizSubmissionDto>> getAllSubmissions() {
        return ResponseEntity.ok(submissionService.getAllSubmissions());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubmission(@PathVariable Long id) {
        submissionService.deleteSubmission(id);
        return ResponseEntity.noContent().build();
    }
}
