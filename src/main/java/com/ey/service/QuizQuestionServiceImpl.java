package com.ey.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ey.dto.QuizQuestionDto;
import com.ey.entity.QuizQuestion;
import com.ey.repository.QuizQuestionRepository;
import com.ey.service.QuizQuestionService;

@Service
public class QuizQuestionServiceImpl implements QuizQuestionService {

    @Autowired
    private QuizQuestionRepository repository;

    private QuizQuestionDto toDto(QuizQuestion question) {
        return new QuizQuestionDto(
                question.getId(),
                question.getTitle(),
                question.getSubject(),
                question.getQuestionText(),
                question.getOptionA(),
                question.getOptionB(),
                question.getOptionC(),
                question.getOptionD(),
                question.getCorrectOption()
        );
    }

    private QuizQuestion toEntity(QuizQuestionDto dto) {
        return new QuizQuestion(
                dto.getId(),
                dto.getTitle(),
                dto.getSubject(),
                dto.getQuestionText(),
                dto.getOptionA(),
                dto.getOptionB(),
                dto.getOptionC(),
                dto.getOptionD(),
                dto.getCorrectOption()
        );
    }

    @Override
    public QuizQuestionDto createQuestion(QuizQuestionDto quizQuestionDto) {
        QuizQuestion saved = repository.save(toEntity(quizQuestionDto));
        return toDto(saved);
    }

    @Override
    public QuizQuestionDto getQuestionById(Long id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }

    @Override
    public List<QuizQuestionDto> getAllQuestions() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public QuizQuestionDto updateQuestion(Long id, QuizQuestionDto quizQuestionDto) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(quizQuestionDto.getTitle());
            existing.setSubject(quizQuestionDto.getSubject());
            existing.setQuestionText(quizQuestionDto.getQuestionText());
            existing.setOptionA(quizQuestionDto.getOptionA());
            existing.setOptionB(quizQuestionDto.getOptionB());
            existing.setOptionC(quizQuestionDto.getOptionC());
            existing.setOptionD(quizQuestionDto.getOptionD());
            existing.setCorrectOption(quizQuestionDto.getCorrectOption());
            return toDto(repository.save(existing));
        }).orElse(null);
    }

    @Override
    public void deleteQuestion(Long id) {
        repository.deleteById(id);
    }
}


