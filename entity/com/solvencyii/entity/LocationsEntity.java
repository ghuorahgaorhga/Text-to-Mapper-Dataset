package com.solvencyii.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class LocationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int locationId;

	private String otherDetails;

	private ArrayList<EventsEntity> eventsList;

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<EventsEntity> getEventsList() {
		return eventsList;
	}

	public void setEventsList(ArrayList<EventsEntity> eventsList) {
		this.eventsList = eventsList;
	}

	@Override
	public String toString() {
		return "LocationsEntity{" +
			(locationId != 0 ? "locationId=" + locationId + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(eventsList != null ? " eventsList=" + eventsList + "," : "") +
			"}";
	}

}