package com.csu1.entity;

import java.io.Serializable;

public class DisciplineEnrollmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int campus;

	private int discipline;

	private int year;

	private int undergraduate;

	private int graduate;

	private CampusesEntity campusesEntity;

	public int getCampus() {
		return campus;
	}

	public void setCampus(int campus) {
		this.campus = campus;
	}

	public int getDiscipline() {
		return discipline;
	}

	public void setDiscipline(int discipline) {
		this.discipline = discipline;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getUndergraduate() {
		return undergraduate;
	}

	public void setUndergraduate(int undergraduate) {
		this.undergraduate = undergraduate;
	}

	public int getGraduate() {
		return graduate;
	}

	public void setGraduate(int graduate) {
		this.graduate = graduate;
	}

	public CampusesEntity getCampusesEntity() {
		return campusesEntity;
	}

	public void setCampusesEntity(CampusesEntity campusesEntity) {
		this.campusesEntity = campusesEntity;
	}

	@Override
	public String toString() {
		return "DisciplineEnrollmentsEntity{" +
			(campus != 0 ? "campus=" + campus + "," : "") +
			(discipline != 0 ? "discipline=" + discipline + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(undergraduate != 0 ? "undergraduate=" + undergraduate + "," : "") +
			(graduate != 0 ? "graduate=" + graduate + "," : "") +
			(campusesEntity != null ? " campusesEntity=" + campusesEntity + "," : "") +
			"}";
	}

}