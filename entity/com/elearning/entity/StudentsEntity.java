package com.elearning.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private String dateOfRegistration;

	private String dateOfLatestLogon;

	private String loginName;

	private String password;

	private String personalName;

	private String middleName;

	private String familyName;

	private ArrayList<StudentCourseEnrolmentEntity> studentCourseEnrolmentList;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateOfRegistration() {
		return dateOfRegistration;
	}

	public void setDateOfRegistration(String dateOfRegistration) {
		this.dateOfRegistration = dateOfRegistration;
	}

	public String getDateOfLatestLogon() {
		return dateOfLatestLogon;
	}

	public void setDateOfLatestLogon(String dateOfLatestLogon) {
		this.dateOfLatestLogon = dateOfLatestLogon;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPersonalName() {
		return personalName;
	}

	public void setPersonalName(String personalName) {
		this.personalName = personalName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getFamilyName() {
		return familyName;
	}

	public void setFamilyName(String familyName) {
		this.familyName = familyName;
	}

	public ArrayList<StudentCourseEnrolmentEntity> getStudentCourseEnrolmentList() {
		return studentCourseEnrolmentList;
	}

	public void setStudentCourseEnrolmentList(ArrayList<StudentCourseEnrolmentEntity> studentCourseEnrolmentList) {
		this.studentCourseEnrolmentList = studentCourseEnrolmentList;
	}

	@Override
	public String toString() {
		return "StudentsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateOfRegistration != null ? " dateOfRegistration=" + dateOfRegistration + "," : "") +
			(dateOfLatestLogon != null ? " dateOfLatestLogon=" + dateOfLatestLogon + "," : "") +
			(loginName != null ? " loginName=" + loginName + "," : "") +
			(password != null ? " password=" + password + "," : "") +
			(personalName != null ? " personalName=" + personalName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(familyName != null ? " familyName=" + familyName + "," : "") +
			(studentCourseEnrolmentList != null ? " studentCourseEnrolmentList=" + studentCourseEnrolmentList + "," : "") +
			"}";
	}

}