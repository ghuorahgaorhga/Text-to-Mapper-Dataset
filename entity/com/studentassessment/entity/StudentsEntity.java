package com.studentassessment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private String studentDetails;

	private PeopleEntity peopleEntity;

	private ArrayList<StudentCourseRegistrationsEntity> studentCourseRegistrationsList;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentDetails() {
		return studentDetails;
	}

	public void setStudentDetails(String studentDetails) {
		this.studentDetails = studentDetails;
	}

	public PeopleEntity getPeopleEntity() {
		return peopleEntity;
	}

	public void setPeopleEntity(PeopleEntity peopleEntity) {
		this.peopleEntity = peopleEntity;
	}

	public ArrayList<StudentCourseRegistrationsEntity> getStudentCourseRegistrationsList() {
		return studentCourseRegistrationsList;
	}

	public void setStudentCourseRegistrationsList(ArrayList<StudentCourseRegistrationsEntity> studentCourseRegistrationsList) {
		this.studentCourseRegistrationsList = studentCourseRegistrationsList;
	}

	@Override
	public String toString() {
		return "StudentsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(studentDetails != null ? " studentDetails=" + studentDetails + "," : "") +
			(peopleEntity != null ? " peopleEntity=" + peopleEntity + "," : "") +
			(studentCourseRegistrationsList != null ? " studentCourseRegistrationsList=" + studentCourseRegistrationsList + "," : "") +
			"}";
	}

}