package com.college3.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class GradeconversionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String lettergrade;

	private float gradepoint;

	private ArrayList<CourseEntity> courseList;

	private ArrayList<StudentEntity> studentList;

	public String getLettergrade() {
		return lettergrade;
	}

	public void setLettergrade(String lettergrade) {
		this.lettergrade = lettergrade;
	}

	public float getGradepoint() {
		return gradepoint;
	}

	public void setGradepoint(float gradepoint) {
		this.gradepoint = gradepoint;
	}

	public ArrayList<CourseEntity> getCourseList() {
		return courseList;
	}

	public void setCourseList(ArrayList<CourseEntity> courseList) {
		this.courseList = courseList;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	@Override
	public String toString() {
		return "GradeconversionEntity{" +
			(lettergrade != null ? " lettergrade=" + lettergrade + "," : "") +
			(gradepoint != 0.0 ? "gradepoint=" + gradepoint + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}