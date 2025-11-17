package com.csu1.entity;

import java.io.Serializable;

public class FacultyEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int campus;

	private int year;

	private Double faculty;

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

	public Double getFaculty() {
		return faculty;
	}

	public void setFaculty(Double faculty) {
		this.faculty = faculty;
	}

	public CampusesEntity getCampusesEntity() {
		return campusesEntity;
	}

	public void setCampusesEntity(CampusesEntity campusesEntity) {
		this.campusesEntity = campusesEntity;
	}

	@Override
	public String toString() {
		return "FacultyEntity{" +
			(campus != 0 ? "campus=" + campus + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(faculty != null ? " faculty=" + faculty + "," : "") +
			(campusesEntity != null ? " campusesEntity=" + campusesEntity + "," : "") +
			"}";
	}

}