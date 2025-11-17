package com.localgovtandlot.entity;

import java.io.Serializable;

public class TimedLocationsOfThingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int thingId;

	private String dateAndTime;

	private String locationCode;

	private ThingsEntity thingsEntity;

	public int getThingId() {
		return thingId;
	}

	public void setThingId(int thingId) {
		this.thingId = thingId;
	}

	public String getDateAndTime() {
		return dateAndTime;
	}

	public void setDateAndTime(String dateAndTime) {
		this.dateAndTime = dateAndTime;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public ThingsEntity getThingsEntity() {
		return thingsEntity;
	}

	public void setThingsEntity(ThingsEntity thingsEntity) {
		this.thingsEntity = thingsEntity;
	}

	@Override
	public String toString() {
		return "TimedLocationsOfThingsEntity{" +
			(thingId != 0 ? "thingId=" + thingId + "," : "") +
			(dateAndTime != null ? " dateAndTime=" + dateAndTime + "," : "") +
			(locationCode != null ? " locationCode=" + locationCode + "," : "") +
			(thingsEntity != null ? " thingsEntity=" + thingsEntity + "," : "") +
			"}";
	}

}