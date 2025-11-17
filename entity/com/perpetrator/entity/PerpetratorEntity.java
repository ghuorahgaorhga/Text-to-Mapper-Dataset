package com.perpetrator.entity;

import java.io.Serializable;

public class PerpetratorEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int perpetratorId;

	private int peopleId;

	private String date;

	private Double year;

	private String location;

	private String country;

	private int killed;

	private int injured;

	private PeopleEntity peopleEntity;

	public int getPerpetratorId() {
		return perpetratorId;
	}

	public void setPerpetratorId(int perpetratorId) {
		this.perpetratorId = perpetratorId;
	}

	public int getPeopleId() {
		return peopleId;
	}

	public void setPeopleId(int peopleId) {
		this.peopleId = peopleId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getYear() {
		return year;
	}

	public void setYear(Double year) {
		this.year = year;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getKilled() {
		return killed;
	}

	public void setKilled(int killed) {
		this.killed = killed;
	}

	public int getInjured() {
		return injured;
	}

	public void setInjured(int injured) {
		this.injured = injured;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	@Override
	public String toString() {
		return "PerpetratorEntity{" +
			(perpetratorId != 0 ? "perpetratorId=" + perpetratorId + "," : "") +
			(peopleId != 0 ? "peopleId=" + peopleId + "," : "") +
			(date != null ? " date=" + date + "," : "") +
			(year != null ? " year=" + year + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(killed != 0 ? "killed=" + killed + "," : "") +
			(injured != 0 ? "injured=" + injured + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			"}";
	}

}