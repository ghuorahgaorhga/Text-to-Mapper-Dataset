package com.studentassessment.entity;

import java.io.Serializable;

public class CandidateAssessmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int candidateId;

	private String qualification;

	private String assessmentDate;

	private String asessmentOutcomeCode;

	private CandidatesEntity candidatesEntity;

	public int getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getAssessmentDate() {
		return assessmentDate;
	}

	public void setAssessmentDate(String assessmentDate) {
		this.assessmentDate = assessmentDate;
	}

	public String getAsessmentOutcomeCode() {
		return asessmentOutcomeCode;
	}

	public void setAsessmentOutcomeCode(String asessmentOutcomeCode) {
		this.asessmentOutcomeCode = asessmentOutcomeCode;
	}

	public CandidatesEntity getCandidatesEntity() {
		return candidatesEntity;
	}

	public void setCandidatesEntity(CandidatesEntity candidatesEntity) {
		this.candidatesEntity = candidatesEntity;
	}

	@Override
	public String toString() {
		return "CandidateAssessmentsEntity{" +
			(candidateId != 0 ? "candidateId=" + candidateId + "," : "") +
			(qualification != null ? " qualification=" + qualification + "," : "") +
			(assessmentDate != null ? " assessmentDate=" + assessmentDate + "," : "") +
			(asessmentOutcomeCode != null ? " asessmentOutcomeCode=" + asessmentOutcomeCode + "," : "") +
			(candidatesEntity != null ? " candidatesEntity=" + candidatesEntity + "," : "") +
			"}";
	}

}