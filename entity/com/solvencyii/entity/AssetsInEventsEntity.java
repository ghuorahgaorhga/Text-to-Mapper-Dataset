package com.solvencyii.entity;

import java.io.Serializable;

public class AssetsInEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int assetId;

	private int eventId;

	private EventsEntity eventsEntity;

	public int getAssetId() {
		return assetId;
	}

	public void setAssetId(int assetId) {
		this.assetId = assetId;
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
		return "AssetsInEventsEntity{" +
			(assetId != 0 ? "assetId=" + assetId + "," : "") +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(eventsEntity != null ? " eventsEntity=" + eventsEntity + "," : "") +
			"}";
	}

}