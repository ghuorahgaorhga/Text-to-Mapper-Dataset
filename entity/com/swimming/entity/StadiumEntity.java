package com.swimming.entity;

import java.io.Serializable;

public class StadiumEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int iD;

	private String name;

	private int capacity;

	private String city;

	private String country;

	private int openingYear;

	private EventEntity eventEntity;

	public int getID() {
		return iD;
	}

	public void setID(int iD) {
		this.iD = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getOpeningYear() {
		return openingYear;
	}

	public void setOpeningYear(int openingYear) {
		this.openingYear = openingYear;
	}

	public EventEntity getEventEntity() {
		return eventEntity;
	}

	public void setEventEntity(EventEntity eventEntity) {
		this.eventEntity = eventEntity;
	}

	@Override
	public String toString() {
		return "StadiumEntity{" +
			(iD != 0 ? "iD=" + iD + "," : "") +
			(name != null ? " name=" + name + "," : "") +
			(capacity != 0 ? "capacity=" + capacity + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(openingYear != 0 ? "openingYear=" + openingYear + "," : "") +
			(eventEntity != null ? " eventEntity=" + eventEntity + "," : "") +
			"}";
	}

}