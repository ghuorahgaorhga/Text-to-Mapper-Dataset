package com.debate.entity;

import java.io.Serializable;

public class DebateEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int debateId;

	private String date;

	private String venue;

	private int numOfAudience;

	private DebatePeopleEntity debatePeopleEntity;

	public int getDebateId() {
		return debateId;
	}

	public void setDebateId(int debateId) {
		this.debateId = debateId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public int getNumOfAudience() {
		return numOfAudience;
	}

	public void setNumOfAudience(int numOfAudience) {
		this.numOfAudience = numOfAudience;
	}

	public DebatePeopleEntity getDebatePeopleEntity() {
		return debatePeopleEntity;
	}

	public void setDebatePeopleEntity(DebatePeopleEntity debatePeopleEntity) {
		this.debatePeopleEntity = debatePeopleEntity;
	}

	@Override
	public String toString() {
		return "DebateEntity{" +
			(debateId != 0 ? "debateId=" + debateId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(venue != null ? " venue=" + venue + "," : "") +
			(numOfAudience != 0 ? "numOfAudience=" + numOfAudience + "," : "") +
			(debatePeopleEntity != null ? " debatePeopleEntity=" + debatePeopleEntity + "," : "") +
			"}";
	}

}