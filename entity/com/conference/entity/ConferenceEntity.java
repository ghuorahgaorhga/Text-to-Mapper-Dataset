package com.conference.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ConferenceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int conferenceId;

	private String conferenceName;

	private int year;

	private String location;

	private ArrayList<ConferenceParticipationEntity> conferenceParticipationList;

	public int getConferenceId() {
		return conferenceId;
	}

	public void setConferenceId(int conferenceId) {
		this.conferenceId = conferenceId;
	}

	public String getConferenceName() {
		return conferenceName;
	}

	public void setConferenceName(String conferenceName) {
		this.conferenceName = conferenceName;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public ArrayList<ConferenceParticipationEntity> getConferenceParticipationList() {
		return conferenceParticipationList;
	}

	public void setConferenceParticipationList(ArrayList<ConferenceParticipationEntity> conferenceParticipationList) {
		this.conferenceParticipationList = conferenceParticipationList;
	}

	@Override
	public String toString() {
		return "ConferenceEntity{" +
			(conferenceId != 0 ? "conferenceId=" + conferenceId + "," : "") +
			(conferenceName != null ? " conferenceName=" + conferenceName + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(conferenceParticipationList != null ? " conferenceParticipationList=" + conferenceParticipationList + "," : "") +
			"}";
	}

}