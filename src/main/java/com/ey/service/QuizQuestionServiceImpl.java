package com.ey.service;

import com.ey.dto.QuizQuestionDto;
import com.ey.entity.QuizQuestion;
import com.ey.entity.User;
import com.ey.repository.QuizQuestionRepository;
import com.ey.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizQuestionServiceImpl implements QuizQuestionService {

    @Autowired
    private QuizQuestionRepository quizRepo;

    @Autowired
    private UserRepository userRepo;

    // Convert Entity to DTO
    private QuizQuestionDto toDto(QuizQuestion entity) {
        QuizQuestionDto dto = new QuizQuestionDto();
        dto.setId(entity.getId());
        dto.setQuestion(entity.getQuestion());
        dto.setOptionA(entity.getOptionA());
        dto.setOptionB(entity.getOptionB());
        dto.setOptionC(entity.getOptionC());
        dto.setOptionD(entity.getOptionD());
        dto.setCorrectOption(entity.getCorrectOption());  
        dto.setTeacherId(entity.getTeacher() != null ? entity.getTeacher().getId() : null);
        return dto;
    }

    // Convert DTO to Entity
    private QuizQuestion toEntity(QuizQuestionDto dto) {
        QuizQuestion q = new QuizQuestion();
        q.setId(dto.getId());
        q.setQuestion(dto.getQuestion());
        q.setOptionA(dto.getOptionA());
        q.setOptionB(dto.getOptionB());
        q.setOptionC(dto.getOptionC());
        q.setOptionD(dto.getOptionD());
        q.setCorrectOption(dto.getCorrectOption());  

        if (dto.getTeacherId() != null) {
            User teacher = userRepo.findById(dto.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));
            q.setTeacher(teacher);
        }

        return q;
    }

    @Override
    public QuizQuestionDto createQuestion(QuizQuestionDto dto) {
        QuizQuestion saved = quizRepo.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public List<QuizQuestionDto> getAllQuestions() {
        return quizRepo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public QuizQuestionDto getQuestionById(Long id) {
        QuizQuestion entity = quizRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz Question not found"));
        return toDto(entity);
    }

    @Override
    public List<QuizQuestionDto> getQuestionsByTeacher(Long teacherId) {
        return quizRepo.findByTeacherId(teacherId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public QuizQuestionDto updateQuestion(Long id, QuizQuestionDto dto) {
        QuizQuestion existing = quizRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz Question not found"));

        existing.setQuestion(dto.getQuestion());
        existing.setOptionA(dto.getOptionA());
        existing.setOptionB(dto.getOptionB());
        existing.setOptionC(dto.getOptionC());
        existing.setOptionD(dto.getOptionD());
        existing.setCorrectOption(dto.getCorrectOption()); 

        return toDto(quizRepo.save(existing));
    }

    @Override
    public void deleteQuestion(Long id) {
        quizRepo.deleteById(id);
    }
}