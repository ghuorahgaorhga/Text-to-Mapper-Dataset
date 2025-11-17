package com.studentassessment.entity;

import java.io.Serializable;

public class CandidatesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int candidateId;

	private String candidateDetails;

	private PeopleEntity peopleEntity;

	private CandidateAssessmentsEntity candidateAssessmentsEntity;

	public int getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}

	public String getCandidateDetails() {
		return candidateDetails;
	}

	public void setCandidateDetails(String candidateDetails) {
		this.candidateDetails = candidateDetails;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	public CandidateAssessmentsEntity getCandidateAssessmentsEntity() {
		return candidateAssessmentsEntity;
	}

	public void setCandidateAssessmentsEntity(CandidateAssessmentsEntity candidateAssessmentsEntity) {
		this.candidateAssessmentsEntity = candidateAssessmentsEntity;
	}

	@Override
	public String toString() {
		return "CandidatesEntity{" +
			(candidateId != 0 ? "candidateId=" + candidateId + "," : "") +
			(candidateDetails != null ? " candidateDetails=" + candidateDetails + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			(candidateAssessmentsEntity != null ? " candidateAssessmentsEntity=" + candidateAssessmentsEntity + "," : "") +
			"}";
	}

}