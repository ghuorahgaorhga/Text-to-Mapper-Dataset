package com.elearning.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CourseAuthorsAndTutorsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int authorId;

	private String authorTutorAtb;

	private String loginName;

	private String password;

	private String personalName;

	private String middleName;

	private String familyName;

	private String genderMf;

	private String addressLine1;

	private ArrayList<CoursesEntity> coursesList;

	public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public String getAuthorTutorAtb() {
		return authorTutorAtb;
	}

	public void setAuthorTutorAtb(String authorTutorAtb) {
		this.authorTutorAtb = authorTutorAtb;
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

	public String getGenderMf() {
		return genderMf;
	}

	public void setGenderMf(String genderMf) {
		this.genderMf = genderMf;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public ArrayList<CoursesEntity> getCoursesList() {
		return coursesList;
	}

	public void setCoursesList(ArrayList<CoursesEntity> coursesList) {
		this.coursesList = coursesList;
	}

	@Override
	public String toString() {
		return "CourseAuthorsAndTutorsEntity{" +
			(authorId != 0 ? "authorId=" + authorId + "," : "") +
			(authorTutorAtb != null ? " authorTutorAtb=" + authorTutorAtb + "," : "") +
			(loginName != null ? " loginName=" + loginName + "," : "") +
			(password != null ? " password=" + password + "," : "") +
			(personalName != null ? " personalName=" + personalName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(familyName != null ? " familyName=" + familyName + "," : "") +
			(genderMf != null ? " genderMf=" + genderMf + "," : "") +
			(addressLine1 != null ? " addressLine1=" + addressLine1 + "," : "") +
			(coursesList != null ? " coursesList=" + coursesList + "," : "") +
			"}";
	}

}