package com.localgovtinalabama.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ParticipantsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int participantId;

	private String participantTypeCode;

	private String participantDetails;

	private ArrayList<EventsEntity> eventsList;

	public int getParticipantId() {
		return participantId;
	}

	public void setParticipantId(int participantId) {
		this.participantId = participantId;
	}

	public String getParticipantTypeCode() {
		return participantTypeCode;
	}

	public void setParticipantTypeCode(String participantTypeCode) {
		this.participantTypeCode = participantTypeCode;
	}

	public String getParticipantDetails() {
		return participantDetails;
	}

	public void setParticipantDetails(String participantDetails) {
		this.participantDetails = participantDetails;
	}

	public ArrayList<EventsEntity> getEventsList() {
		return eventsList;
	}

	public void setEventsList(ArrayList<EventsEntity> eventsList) {
		this.eventsList = eventsList;
	}

	@Override
	public String toString() {
		return "ParticipantsEntity{" +
			(participantId != 0 ? "participantId=" + participantId + "," : "") +
			(participantTypeCode != null ? " participantTypeCode=" + participantTypeCode + "," : "") +
			(participantDetails != null ? " participantDetails=" + participantDetails + "," : "") +
			(eventsList != null ? " eventsList=" + eventsList + "," : "") +
			"}";
	}

}