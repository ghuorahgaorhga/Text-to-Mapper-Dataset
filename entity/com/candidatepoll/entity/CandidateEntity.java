package com.candidatepoll.entity;

import java.io.Serializable;

public class CandidateEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int candidateId;

	private int peopleId;

	private String pollSource;

	private String date;

	private Double supportRate;

	private Double considerRate;

	private Double opposeRate;

	private Double unsureRate;

	private PeopleEntity peopleEntity;

	public int getCandidateId() {
		return candidateId;
	}

	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public String getPollSource() {
		return pollSource;
	}

	public void setPollSource(String pollSource) {
		this.pollSource = pollSource;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getSupportRate() {
		return supportRate;
	}

	public void setSupportRate(Double supportRate) {
		this.supportRate = supportRate;
	}

	public Double getConsiderRate() {
		return considerRate;
	}

	public void setConsiderRate(Double considerRate) {
		this.considerRate = considerRate;
	}

	public Double getOpposeRate() {
		return opposeRate;
	}

	public void setOpposeRate(Double opposeRate) {
		this.opposeRate = opposeRate;
	}

	public Double getUnsureRate() {
		return unsureRate;
	}

	public void setUnsureRate(Double unsureRate) {
		this.unsureRate = unsureRate;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "CandidateEntity{" +
			(candidateId != 0 ? "candidateId=" + candidateId + "," : "") +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(pollSource != null ? " pollSource=" + pollSource + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(supportRate != null ? " supportRate=" + supportRate + "," : "") +
			(considerRate != null ? " considerRate=" + considerRate + "," : "") +
			(opposeRate != null ? " opposeRate=" + opposeRate + "," : "") +
			(unsureRate != null ? " unsureRate=" + unsureRate + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}