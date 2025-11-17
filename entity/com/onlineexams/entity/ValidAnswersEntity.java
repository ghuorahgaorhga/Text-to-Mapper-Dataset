package com.onlineexams.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ValidAnswersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int validAnswerId;

	private int questionId;

	private String validAnswerText;

	private QuestionsEntity questionsEntity;

	private ArrayList<StudentAssessmentsEntity> studentAssessmentsList;

	public int getValidAnswerId() {
		return validAnswerId;
	}

	public void setValidAnswerId(int validAnswerId) {
		this.validAnswerId = validAnswerId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public String getValidAnswerText() {
		return validAnswerText;
	}

	public void setValidAnswerText(String validAnswerText) {
		this.validAnswerText = validAnswerText;
	}

	public QuestionsEntity getQuestionsEntity() {
		return questionsEntity;
	}

	public void setQuestionsEntity(QuestionsEntity questionsEntity) {
		this.questionsEntity = questionsEntity;
	}

	public ArrayList<StudentAssessmentsEntity> getStudentAssessmentsList() {
		return studentAssessmentsList;
	}

	public void setStudentAssessmentsList(ArrayList<StudentAssessmentsEntity> studentAssessmentsList) {
		this.studentAssessmentsList = studentAssessmentsList;
	}

	@Override
	public String toString() {
		return "ValidAnswersEntity{" +
			(validAnswerId != 0 ? "validAnswerId=" + validAnswerId + "," : "") +
			(questionId != 0 ? "questionId=" + questionId + "," : "") +
			(validAnswerText != null ? " validAnswerText=" + validAnswerText + "," : "") +
			(questionsEntity != null ? " questionsEntity=" + questionsEntity + "," : "") +
			(studentAssessmentsList != null ? " studentAssessmentsList=" + studentAssessmentsList + "," : "") +
			"}";
	}

}