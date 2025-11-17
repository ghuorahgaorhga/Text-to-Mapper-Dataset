package com.studenttranscriptstracking.entity;

import java.io.Serializable;

public class SectionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int sectionId;

	private int courseId;

	private String sectionName;

	private String sectionDescription;

	private String otherDetails;

	private CoursesEntity coursesEntity;

	public int getSectionId() {
		return sectionId;
	}

	public void setSectionId(int sectionId) {
		this.sectionId = sectionId;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getSectionName() {
		return sectionName;
	}

	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
	}

	public String getSectionDescription() {
		return sectionDescription;
	}

	public void setSectionDescription(String sectionDescription) {
		this.sectionDescription = sectionDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public CoursesEntity getCoursesEntity() {
		return coursesEntity;
	}

	public void setCoursesEntity(CoursesEntity coursesEntity) {
		this.coursesEntity = coursesEntity;
	}

	@Override
	public String toString() {
		return "SectionsEntity{" +
			(sectionId != 0 ? "sectionId=" + sectionId + "," : "") +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(sectionName != null ? " sectionName=" + sectionName + "," : "") +
			(sectionDescription != null ? " sectionDescription=" + sectionDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(coursesEntity != null ? " coursesEntity=" + coursesEntity + "," : "") +
			"}";
	}

}