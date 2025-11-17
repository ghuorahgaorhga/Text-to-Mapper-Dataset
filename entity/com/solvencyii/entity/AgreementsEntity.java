package com.solvencyii.entity;

import java.io.Serializable;

public class AgreementsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int documentId;

	private int eventId;

	private EventsEntity eventsEntity;

	public int getDocumentId() {
		return documentId;
	}

	public void setDocumentId(int documentId) {
		this.documentId = documentId;
	}

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public EventsEntity getEventsEntity() {
		return eventsEntity;
	}

	public void setEventsEntity(EventsEntity eventsEntity) {
		this.eventsEntity = eventsEntity;
	}

	@Override
	public String toString() {
		return "AgreementsEntity{" +
			(documentId != 0 ? "documentId=" + documentId + "," : "") +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(eventsEntity != null ? " eventsEntity=" + eventsEntity + "," : "") +
			"}";
	}

}