package com.localgovtinalabama.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int serviceId;

	private String serviceTypeCode;

	private ArrayList<EventsEntity> eventsList;

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceTypeCode() {
		return serviceTypeCode;
	}

	public void setServiceTypeCode(String serviceTypeCode) {
		this.serviceTypeCode = serviceTypeCode;
	}

	public ArrayList<EventsEntity> getEventsList() {
		return eventsList;
	}

	public void setEventsList(ArrayList<EventsEntity> eventsList) {
		this.eventsList = eventsList;
	}

	@Override
	public String toString() {
		return "ServicesEntity{" +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(serviceTypeCode != null ? " serviceTypeCode=" + serviceTypeCode + "," : "") +
			(eventsList != null ? " eventsList=" + eventsList + "," : "") +
			"}";
	}

}