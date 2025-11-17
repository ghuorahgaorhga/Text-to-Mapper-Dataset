package com.onlineexams.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ExamsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int examId;

	private String subjectCode;

	private String examDate;

	private String examName;

	private ArrayList<QuestionsEntity> questionsList;

	public int getExamId() {
		return examId;
	}

	public void setExamId(int examId) {
		this.examId = examId;
	}

	public String getSubjectCode() {
		return subjectCode;
	}

	public void setSubjectCode(String subjectCode) {
		this.subjectCode = subjectCode;
	}

	public String getExamDate() {
		return examDate;
	}

	public void setExamDate(String examDate) {
		this.examDate = examDate;
	}

	public String getExamName() {
		return examName;
	}

	public void setExamName(String examName) {
		this.examName = examName;
	}

	public ArrayList<QuestionsEntity> getQuestionsList() {
		return questionsList;
	}

	public void setQuestionsList(ArrayList<QuestionsEntity> questionsList) {
		this.questionsList = questionsList;
	}

	@Override
	public String toString() {
		return "ExamsEntity{" +
			(examId != 0 ? "examId=" + examId + "," : "") +
			(subjectCode != null ? " subjectCode=" + subjectCode + "," : "") +
			(examDate != null ? " examDate=" + examDate + "," : "") +
			(examName != null ? " examName=" + examName + "," : "") +
			(questionsList != null ? " questionsList=" + questionsList + "," : "") +
			"}";
	}

}