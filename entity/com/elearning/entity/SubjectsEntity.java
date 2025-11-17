package com.elearning.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class SubjectsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int subjectId;

	private String subjectName;

	private ArrayList<CoursesEntity> coursesList;

	public int getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(int subjectId) {
		this.subjectId = subjectId;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public ArrayList<CoursesEntity> getCoursesList() {
		return coursesList;
	}

	public void setCoursesList(ArrayList<CoursesEntity> coursesList) {
		this.coursesList = coursesList;
	}

	@Override
	public String toString() {
		return "SubjectsEntity{" +
			(subjectId != 0 ? "subjectId=" + subjectId + "," : "") +
			(subjectName != null ? " subjectName=" + subjectName + "," : "") +
			(coursesList != null ? " coursesList=" + coursesList + "," : "") +
			"}";
	}

}