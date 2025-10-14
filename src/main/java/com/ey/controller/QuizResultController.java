package com.ey.controller;

import com.ey.dto.QuizResultResponse;
import com.ey.dto.QuizSubmissionRequest;
import com.ey.service.QuizResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/results")
public class QuizResultController {

    @Autowired
    private QuizResultService quizResultService;

    //sStudent submits quiz
    @PostMapping("/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(@RequestBody QuizSubmissionRequest request) {
        QuizResultResponse result = quizResultService.evaluateAndSaveResult(request);
        return ResponseEntity.ok(result);
    }

    //Get student result
    @GetMapping("/{studentId}/{quizId}")
    public ResponseEntity<QuizResultResponse> getResult(
            @PathVariable Long studentId,
            @PathVariable Long quizId) {
        QuizResultResponse result = quizResultService.getResultForStudent(studentId, quizId);
        return ResponseEntity.ok(result);
    }
}
