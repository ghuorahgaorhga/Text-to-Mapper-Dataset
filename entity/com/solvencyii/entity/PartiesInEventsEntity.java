package com.solvencyii.entity;

import java.io.Serializable;

public class PartiesInEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int partyId;

	private int eventId;

	private String roleCode;

	private EventsEntity eventsEntity;

	private PartiesEntity partiesEntity;

	public int getPartyId() {
		return partyId;
	}

	public void setPartyId(int partyId) {
		this.partyId = partyId;
	}

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public EventsEntity getEventsEntity() {
		return eventsEntity;
	}

	public void setEventsEntity(EventsEntity eventsEntity) {
		this.eventsEntity = eventsEntity;
	}

	public PartiesEntity getPartiesEntity() {
		return partiesEntity;
	}

	public void setPartiesEntity(PartiesEntity partiesEntity) {
		this.partiesEntity = partiesEntity;
	}

	@Override
	public String toString() {
		return "PartiesInEventsEntity{" +
			(partyId != 0 ? "partyId=" + partyId + "," : "") +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(eventsEntity != null ? " eventsEntity=" + eventsEntity + "," : "") +
			(partiesEntity != null ? " partiesEntity=" + partiesEntity + "," : "") +
			"}";
	}

}