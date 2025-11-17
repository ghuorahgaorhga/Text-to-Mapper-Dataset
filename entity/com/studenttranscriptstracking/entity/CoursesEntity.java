package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CoursesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int courseId;

	private String courseName;

	private String courseDescription;

	private String otherDetails;

	private ArrayList<SectionsEntity> sectionsList;

	private ArrayList<StudentEnrolmentCoursesEntity> studentEnrolmentCoursesList;

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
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

	public ArrayList<SectionsEntity> getSectionsList() {
		return sectionsList;
	}

	public void setSectionsList(ArrayList<SectionsEntity> sectionsList) {
		this.sectionsList = sectionsList;
	}

	public ArrayList<StudentEnrolmentCoursesEntity> getStudentEnrolmentCoursesList() {
		return studentEnrolmentCoursesList;
	}

	public void setStudentEnrolmentCoursesList(ArrayList<StudentEnrolmentCoursesEntity> studentEnrolmentCoursesList) {
		this.studentEnrolmentCoursesList = studentEnrolmentCoursesList;
	}

	@Override
	public String toString() {
		return "CoursesEntity{" +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(courseName != null ? " courseName=" + courseName + "," : "") +
			(courseDescription != null ? " courseDescription=" + courseDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(sectionsList != null ? " sectionsList=" + sectionsList + "," : "") +
			(studentEnrolmentCoursesList != null ? " studentEnrolmentCoursesList=" + studentEnrolmentCoursesList + "," : "") +
			"}";
	}

}