package com.csu1.entity;

import java.io.Serializable;

public class EnrollmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int campus;

	private int year;

	private int totalEnrollmentAy;

	private int fTEAy;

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

	public int getTotalEnrollmentAy() {
		return totalEnrollmentAy;
	}

	public void setTotalEnrollmentAy(int totalEnrollmentAy) {
		this.totalEnrollmentAy = totalEnrollmentAy;
	}

	public int getFTEAy() {
		return fTEAy;
	}

	public void setFTEAy(int fTEAy) {
		this.fTEAy = fTEAy;
	}

	public CampusesEntity getCampusesEntity() {
		return campusesEntity;
	}

	public void setCampusesEntity(CampusesEntity campusesEntity) {
		this.campusesEntity = campusesEntity;
	}

	@Override
	public String toString() {
		return "EnrollmentsEntity{" +
			(campus != 0 ? "campus=" + campus + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(totalEnrollmentAy != 0 ? "totalEnrollmentAy=" + totalEnrollmentAy + "," : "") +
			(fTEAy != 0 ? "fTEAy=" + fTEAy + "," : "") +
			(campusesEntity != null ? " campusesEntity=" + campusesEntity + "," : "") +
			"}";
	}

}