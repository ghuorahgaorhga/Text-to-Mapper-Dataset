package com.onlineexams.entity;

import java.io.Serializable;

public class QuestionsInExamsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int examId;

	private int questionId;

	private StudentAnswersEntity studentAnswersEntity;

	public int getExamId() {
		return examId;
	}

	public void setExamId(int examId) {
		this.examId = examId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public StudentAnswersEntity getStudentAnswersEntity() {
		return studentAnswersEntity;
	}

	public void setStudentAnswersEntity(StudentAnswersEntity studentAnswersEntity) {
		this.studentAnswersEntity = studentAnswersEntity;
	}

	@Override
	public String toString() {
		return "QuestionsInExamsEntity{" +
			(examId != 0 ? "examId=" + examId + "," : "") +
			(questionId != 0 ? "questionId=" + questionId + "," : "") +
			(studentAnswersEntity != null ? " studentAnswersEntity=" + studentAnswersEntity + "," : "") +
			"}";
	}

}