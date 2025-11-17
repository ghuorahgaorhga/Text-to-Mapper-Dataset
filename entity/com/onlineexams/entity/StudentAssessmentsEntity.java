package com.onlineexams.entity;

import java.io.Serializable;

public class StudentAssessmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String studentAnswerId;

	private int validAnswerId;

	private String studentAnswerText;

	private String satisfactoryYn;

	private String assessment;

	private ValidAnswersEntity validAnswersEntity;

	public String getStudentAnswerId() {
		return studentAnswerId;
	}

	public void setStudentAnswerId(String studentAnswerId) {
		this.studentAnswerId = studentAnswerId;
	}

	public int getValidAnswerId() {
		return validAnswerId;
	}

	public void setValidAnswerId(int validAnswerId) {
		this.validAnswerId = validAnswerId;
	}

	public String getStudentAnswerText() {
		return studentAnswerText;
	}

	public void setStudentAnswerText(String studentAnswerText) {
		this.studentAnswerText = studentAnswerText;
	}

	public String getSatisfactoryYn() {
		return satisfactoryYn;
	}

	public void setSatisfactoryYn(String satisfactoryYn) {
		this.satisfactoryYn = satisfactoryYn;
	}

	public String getAssessment() {
		return assessment;
	}

	public void setAssessment(String assessment) {
		this.assessment = assessment;
	}

	public ValidAnswersEntity getValidAnswersEntity() {
		return validAnswersEntity;
	}

	public void setValidAnswersEntity(ValidAnswersEntity validAnswersEntity) {
		this.validAnswersEntity = validAnswersEntity;
	}

	@Override
	public String toString() {
		return "StudentAssessmentsEntity{" +
			(studentAnswerId != null ? " studentAnswerId=" + studentAnswerId + "," : "") +
			(validAnswerId != 0 ? "validAnswerId=" + validAnswerId + "," : "") +
			(studentAnswerText != null ? " studentAnswerText=" + studentAnswerText + "," : "") +
			(satisfactoryYn != null ? " satisfactoryYn=" + satisfactoryYn + "," : "") +
			(assessment != null ? " assessment=" + assessment + "," : "") +
			(validAnswersEntity != null ? " validAnswersEntity=" + validAnswersEntity + "," : "") +
			"}";
	}

}