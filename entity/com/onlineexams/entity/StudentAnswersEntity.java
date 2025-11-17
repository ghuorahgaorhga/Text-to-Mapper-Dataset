package com.onlineexams.entity;

import java.io.Serializable;

public class StudentAnswersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentAnswerId;

	private int examId;

	private int questionId;

	private int studentId;

	private String dateOfAnswer;

	private String comments;

	private String satisfactoryYn;

	private String studentAnswerText;

	private QuestionsInExamsEntity questionsInExamsEntity;

	private StudentsEntity studentsEntity;

	public int getStudentAnswerId() {
		return studentAnswerId;
	}

	public void setStudentAnswerId(int studentAnswerId) {
		this.studentAnswerId = studentAnswerId;
	}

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

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateOfAnswer() {
		return dateOfAnswer;
	}

	public void setDateOfAnswer(String dateOfAnswer) {
		this.dateOfAnswer = dateOfAnswer;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSatisfactoryYn() {
		return satisfactoryYn;
	}

	public void setSatisfactoryYn(String satisfactoryYn) {
		this.satisfactoryYn = satisfactoryYn;
	}

	public String getStudentAnswerText() {
		return studentAnswerText;
	}

	public void setStudentAnswerText(String studentAnswerText) {
		this.studentAnswerText = studentAnswerText;
	}

	public QuestionsInExamsEntity getQuestionsInExamsEntity() {
		return questionsInExamsEntity;
	}

	public void setQuestionsInExamsEntity(QuestionsInExamsEntity questionsInExamsEntity) {
		this.questionsInExamsEntity = questionsInExamsEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "StudentAnswersEntity{" +
			(studentAnswerId != 0 ? "studentAnswerId=" + studentAnswerId + "," : "") +
			(examId != 0 ? "examId=" + examId + "," : "") +
			(questionId != 0 ? "questionId=" + questionId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateOfAnswer != null ? " dateOfAnswer=" + dateOfAnswer + "," : "") +
			(comments != null ? " comments=" + comments + "," : "") +
			(satisfactoryYn != null ? " satisfactoryYn=" + satisfactoryYn + "," : "") +
			(studentAnswerText != null ? " studentAnswerText=" + studentAnswerText + "," : "") +
			(questionsInExamsEntity != null ? " questionsInExamsEntity=" + questionsInExamsEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}