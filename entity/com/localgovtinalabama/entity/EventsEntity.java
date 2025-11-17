package com.localgovtinalabama.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int eventId;

	private int serviceId;

	private String eventDetails;

	private ServicesEntity servicesEntity;

	private ArrayList<ParticipantsEntity> participantsList;

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getEventDetails() {
		return eventDetails;
	}

	public void setEventDetails(String eventDetails) {
		this.eventDetails = eventDetails;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	public ArrayList<ParticipantsEntity> getParticipantsList() {
		return participantsList;
	}

	public void setParticipantsList(ArrayList<ParticipantsEntity> participantsList) {
		this.participantsList = participantsList;
	}

	@Override
	public String toString() {
		return "EventsEntity{" +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(eventDetails != null ? " eventDetails=" + eventDetails + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			(participantsList != null ? " participantsList=" + participantsList + "," : "") +
			"}";
	}

}