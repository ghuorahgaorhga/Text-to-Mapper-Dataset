package com.localgovtandlot.entity;

import java.io.Serializable;

public class TimedStatusOfThingsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int thingId;

	private String dateAndDate;

	private String statusOfThingCode;

	private ThingsEntity thingsEntity;

	public int getThingId() {
		return thingId;
	}

	public void setThingId(int thingId) {
		this.thingId = thingId;
	}

	public String getDateAndDate() {
		return dateAndDate;
	}

	public void setDateAndDate(String dateAndDate) {
		this.dateAndDate = dateAndDate;
	}

	public String getStatusOfThingCode() {
		return statusOfThingCode;
	}

	public void setStatusOfThingCode(String statusOfThingCode) {
		this.statusOfThingCode = statusOfThingCode;
	}

	public ThingsEntity getThingsEntity() {
		return thingsEntity;
	}

	public void setThingsEntity(ThingsEntity thingsEntity) {
		this.thingsEntity = thingsEntity;
	}

	@Override
	public String toString() {
		return "TimedStatusOfThingsEntity{" +
			(thingId != 0 ? "thingId=" + thingId + "," : "") +
			(dateAndDate != null ? " dateAndDate=" + dateAndDate + "," : "") +
			(statusOfThingCode != null ? " statusOfThingCode=" + statusOfThingCode + "," : "") +
			(thingsEntity != null ? " thingsEntity=" + thingsEntity + "," : "") +
			"}";
	}

}