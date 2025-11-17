package com.onlineexams.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class QuestionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int questionId;

	private String typeOfQuestionCode;

	private String questionText;

	private ArrayList<ExamsEntity> examsList;

	private ArrayList<ValidAnswersEntity> validAnswersList;

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public String getTypeOfQuestionCode() {
		return typeOfQuestionCode;
	}

	public void setTypeOfQuestionCode(String typeOfQuestionCode) {
		this.typeOfQuestionCode = typeOfQuestionCode;
	}

	public String getQuestionText() {
		return questionText;
	}

	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}

	public ArrayList<ExamsEntity> getExamsList() {
		return examsList;
	}

	public void setExamsList(ArrayList<ExamsEntity> examsList) {
		this.examsList = examsList;
	}

	public ArrayList<ValidAnswersEntity> getValidAnswersList() {
		return validAnswersList;
	}

	public void setValidAnswersList(ArrayList<ValidAnswersEntity> validAnswersList) {
		this.validAnswersList = validAnswersList;
	}

	@Override
	public String toString() {
		return "QuestionsEntity{" +
			(questionId != 0 ? "questionId=" + questionId + "," : "") +
			(typeOfQuestionCode != null ? " typeOfQuestionCode=" + typeOfQuestionCode + "," : "") +
			(questionText != null ? " questionText=" + questionText + "," : "") +
			(examsList != null ? " examsList=" + examsList + "," : "") +
			(validAnswersList != null ? " validAnswersList=" + validAnswersList + "," : "") +
			"}";
	}

}