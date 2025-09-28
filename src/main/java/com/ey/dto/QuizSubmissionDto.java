
package com.ey.dto;

import java.time.LocalDateTime;

public class QuizSubmissionDto {
    private Long id;
    private int score;
    private LocalDateTime submittedAt;
    private Long studentId;
    private Long quizqid;
	public QuizSubmissionDto(Long id, int score, LocalDateTime submittedAt, Long studentId, Long quizqid) {
		super();
		this.id = id;
		this.score = score;
		this.submittedAt = submittedAt;
		this.studentId = studentId;
		this.quizqid = quizqid;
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
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public Long getQuizqid() {
		return quizqid;
	}
	public void setQuizqid(Long quizqid) {
		this.quizqid = quizqid;
	}
	public QuizSubmissionDto() {
		super();
	}
    
    
    
}


