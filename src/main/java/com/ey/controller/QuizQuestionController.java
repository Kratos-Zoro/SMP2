package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ey.dto.QuizQuestionDto;
import com.ey.service.QuizQuestionService;

@RestController
@RequestMapping("/api/questions")
public class QuizQuestionController {

    @Autowired
    private QuizQuestionService service;

    @PostMapping
    public ResponseEntity<QuizQuestionDto> createQuestion(@RequestBody QuizQuestionDto dto) {
        return ResponseEntity.ok(service.createQuestion(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuizQuestionDto> getQuestionById(@PathVariable Long id) {
        QuizQuestionDto dto = service.getQuestionById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<QuizQuestionDto>> getAllQuestions() {
        return ResponseEntity.ok(service.getAllQuestions());
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuizQuestionDto> updateQuestion(@PathVariable Long id, @RequestBody QuizQuestionDto dto) {
        QuizQuestionDto updated = service.updateQuestion(id, dto);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        service.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}
