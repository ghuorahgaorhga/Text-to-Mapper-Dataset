package com.localgovtinalabama.entity;

import java.io.Serializable;

public class ParticipantsInEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int eventId;

	private int participantId;

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public int getParticipantId() {
		return participantId;
	}

	public void setParticipantId(int participantId) {
		this.participantId = participantId;
	}

	@Override
	public String toString() {
		return "ParticipantsInEventsEntity{" +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(participantId != 0 ? "participantId=" + participantId + "," : "") +
			"}";
	}

}