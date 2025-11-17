package com.csu1.entity;

import java.io.Serializable;

public class DegreesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int year;

	private int campus;

	private int degrees;

	private CampusesEntity campusesEntity;

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getCampus() {
		return campus;
	}

	public void setCampus(int campus) {
		this.campus = campus;
	}

	public int getDegrees() {
		return degrees;
	}

	public void setDegrees(int degrees) {
		this.degrees = degrees;
	}

	public CampusesEntity getCampusesEntity() {
		return campusesEntity;
	}

	public void setCampusesEntity(CampusesEntity campusesEntity) {
		this.campusesEntity = campusesEntity;
	}

	@Override
	public String toString() {
		return "DegreesEntity{" +
			(year != 0 ? "year=" + year + "," : "") +
			(campus != 0 ? "campus=" + campus + "," : "") +
			(degrees != 0 ? "degrees=" + degrees + "," : "") +
			(campusesEntity != null ? " campusesEntity=" + campusesEntity + "," : "") +
			"}";
	}

}