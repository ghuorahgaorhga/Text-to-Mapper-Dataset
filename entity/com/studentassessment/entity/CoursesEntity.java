package com.studentassessment.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CoursesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String courseId;

	private String courseName;

	private String courseDescription;

	private String otherDetails;

	private ArrayList<StudentCourseRegistrationsEntity> studentCourseRegistrationsList;

	public String getCourseId() {
		return courseId;
	}

	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getCourseDescription() {
		return courseDescription;
	}

	public void setCourseDescription(String courseDescription) {
		this.courseDescription = courseDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<StudentCourseRegistrationsEntity> getStudentCourseRegistrationsList() {
		return studentCourseRegistrationsList;
	}

	public void setStudentCourseRegistrationsList(ArrayList<StudentCourseRegistrationsEntity> studentCourseRegistrationsList) {
		this.studentCourseRegistrationsList = studentCourseRegistrationsList;
	}

	@Override
	public String toString() {
		return "CoursesEntity{" +
			(courseId != null ? " courseId=" + courseId + "," : "") +
			(courseName != null ? " courseName=" + courseName + "," : "") +
			(courseDescription != null ? " courseDescription=" + courseDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentCourseRegistrationsList != null ? " studentCourseRegistrationsList=" + studentCourseRegistrationsList + "," : "") +
			"}";
	}

}