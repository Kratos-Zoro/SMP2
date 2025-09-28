package com.ey.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class QuizSubmission {
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private int score;
	private LocalDateTime submittedAt;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User student;
	
	@ManyToOne
	@JoinColumn(name = "quizquestion_id")
	private QuizQuestion quizqId;

	public QuizSubmission(Long id, int score, LocalDateTime submittedAt, User student, QuizQuestion quizqId) {
		super();
		this.id = id;
		this.score = score;
		this.submittedAt = submittedAt;
		this.student = student;
		this.quizqId = quizqId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public LocalDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(LocalDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

	public User getStudent() {
		return student;
	}

	public void setStudent(User student) {
		this.student = student;
	}

	public QuizQuestion getQuizqId() {
		return quizqId;
	}

	public void setQuizqId(QuizQuestion quizqId) {
		this.quizqId = quizqId;
	}

	public QuizSubmission() {
		super();
	}
	
	
}
