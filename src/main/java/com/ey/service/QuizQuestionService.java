package com.ey.service;

import java.util.List;

import com.ey.dto.QuizQuestionDto;

public interface QuizQuestionService {
    QuizQuestionDto createQuestion(QuizQuestionDto quizQuestionDto);
    QuizQuestionDto getQuestionById(Long id);
    List<QuizQuestionDto> getAllQuestions();
    QuizQuestionDto updateQuestion(Long id, QuizQuestionDto quizQuestionDto);
    void deleteQuestion(Long id);
}


