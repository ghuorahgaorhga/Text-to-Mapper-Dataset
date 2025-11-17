package com.csu1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CampusesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

	private String campus;

	private String location;

	private String county;

	private int year;

	private CsuFeesEntity csuFeesEntity;

	private ArrayList<DegreesEntity> degreesList;

	private ArrayList<DisciplineEnrollmentsEntity> disciplineEnrollmentsList;

	private ArrayList<EnrollmentsEntity> enrollmentsList;

	private ArrayList<FacultyEntity> facultyList;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCampus() {
		return campus;
	}

	public void setCampus(String campus) {
		this.campus = campus;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public CsuFeesEntity getCsuFeesEntity() {
		return csuFeesEntity;
	}

	public void setCsuFeesEntity(CsuFeesEntity csuFeesEntity) {
		this.csuFeesEntity = csuFeesEntity;
	}

	public ArrayList<DegreesEntity> getDegreesList() {
		return degreesList;
	}

	public void setDegreesList(ArrayList<DegreesEntity> degreesList) {
		this.degreesList = degreesList;
	}

	public ArrayList<DisciplineEnrollmentsEntity> getDisciplineEnrollmentsList() {
		return disciplineEnrollmentsList;
	}

	public void setDisciplineEnrollmentsList(ArrayList<DisciplineEnrollmentsEntity> disciplineEnrollmentsList) {
		this.disciplineEnrollmentsList = disciplineEnrollmentsList;
	}

	public ArrayList<EnrollmentsEntity> getEnrollmentsList() {
		return enrollmentsList;
	}

	public void setEnrollmentsList(ArrayList<EnrollmentsEntity> enrollmentsList) {
		this.enrollmentsList = enrollmentsList;
	}

	public ArrayList<FacultyEntity> getFacultyList() {
		return facultyList;
	}

	public void setFacultyList(ArrayList<FacultyEntity> facultyList) {
		this.facultyList = facultyList;
	}

	@Override
	public String toString() {
		return "CampusesEntity{" +
			(id != 0 ? "id=" + id + "," : "") +
			(campus != null ? " campus=" + campus + "," : "") +
			(location != null ? " location=" + location + "," : "") +
			(county != null ? " county=" + county + "," : "") +
			(year != 0 ? "year=" + year + "," : "") +
			(csuFeesEntity != null ? " csuFeesEntity=" + csuFeesEntity + "," : "") +
			(degreesList != null ? " degreesList=" + degreesList + "," : "") +
			(disciplineEnrollmentsList != null ? " disciplineEnrollmentsList=" + disciplineEnrollmentsList + "," : "") +
			(enrollmentsList != null ? " enrollmentsList=" + enrollmentsList + "," : "") +
			(facultyList != null ? " facultyList=" + facultyList + "," : "") +
			"}";
	}

}