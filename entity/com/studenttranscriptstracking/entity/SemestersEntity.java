package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SemestersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int semesterId;

	private String semesterName;

	private String semesterDescription;

	private String otherDetails;

	private ArrayList<StudentEnrolmentEntity> studentEnrolmentList;

	public int getSemesterId() {
		return semesterId;
	}

	public void setSemesterId(int semesterId) {
		this.semesterId = semesterId;
	}

	public String getSemesterName() {
		return semesterName;
	}

	public void setSemesterName(String semesterName) {
		this.semesterName = semesterName;
	}

	public String getSemesterDescription() {
		return semesterDescription;
	}

	public void setSemesterDescription(String semesterDescription) {
		this.semesterDescription = semesterDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<StudentEnrolmentEntity> getStudentEnrolmentList() {
		return studentEnrolmentList;
	}

	public void setStudentEnrolmentList(ArrayList<StudentEnrolmentEntity> studentEnrolmentList) {
		this.studentEnrolmentList = studentEnrolmentList;
	}

	@Override
	public String toString() {
		return "SemestersEntity{" +
			(semesterId != 0 ? "semesterId=" + semesterId + "," : "") +
			(semesterName != null ? " semesterName=" + semesterName + "," : "") +
			(semesterDescription != null ? " semesterDescription=" + semesterDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentEnrolmentList != null ? " studentEnrolmentList=" + studentEnrolmentList + "," : "") +
			"}";
	}

}