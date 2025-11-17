package com.csu1.entity;

import java.io.Serializable;

public class CsuFeesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int campus;

	private int year;

	private int campusFee;

	private CampusesEntity campusesEntity;

	public int getCampus() {
		return campus;
	}

	public void setCampus(int campus) {
		this.campus = campus;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getCampusFee() {
		return campusFee;
	}

	public void setCampusFee(int campusFee) {
		this.campusFee = campusFee;
	}

	public CampusesEntity getCampusesEntity() {
		return campusesEntity;
	}

	public void setCampusesEntity(CampusesEntity campusesEntity) {
		this.campusesEntity = campusesEntity;
	}

	@Override
	public String toString() {
		return "CsuFeesEntity{" +
			(campus != 0 ? "campus=" + campus + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(campusFee != 0 ? "campusFee=" + campusFee + "," : "") +
			(campusesEntity != null ? " campusesEntity=" + campusesEntity + "," : "") +
			"}";
	}

}