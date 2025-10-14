package com.ey.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ey.dto.QuizQuestionDto;
import com.ey.service.QuizQuestionService;

@RestController
@RequestMapping("/api/quizquestion")
@CrossOrigin(origins = "*")
public class QuizQuestionController {

    @Autowired
    private QuizQuestionService quizQuestionService;

    @PostMapping
    public QuizQuestionDto createQuestion(@RequestBody QuizQuestionDto dto) {
        return quizQuestionService.createQuestion(dto);
    }

    @GetMapping
    public List<QuizQuestionDto> getAllQuestions() {
        return quizQuestionService.getAllQuestions();
    }

    @GetMapping("/teacher/{teacherId}")
    public List<QuizQuestionDto> getQuestionsByTeacher(@PathVariable Long teacherId) {
        return quizQuestionService.getQuestionsByTeacher(teacherId);
    }

    @GetMapping("/{id}")
    public QuizQuestionDto getQuestionById(@PathVariable Long id) {
        return quizQuestionService.getQuestionById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(@PathVariable Long id) {
        quizQuestionService.deleteQuestion(id);
    }
}

