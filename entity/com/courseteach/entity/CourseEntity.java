package com.courseteach.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CourseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int courseId;

	private String staringDate;

	private String course;

	private ArrayList<CourseArrangeEntity> courseArrangeList;

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getStaringDate() {
		return staringDate;
	}

	public void setStaringDate(String staringDate) {
		this.staringDate = staringDate;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public ArrayList<CourseArrangeEntity> getCourseArrangeList() {
		return courseArrangeList;
	}

	public void setCourseArrangeList(ArrayList<CourseArrangeEntity> courseArrangeList) {
		this.courseArrangeList = courseArrangeList;
	}

	@Override
	public String toString() {
		return "CourseEntity{" +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(staringDate != null ? " staringDate=" + staringDate + "," : "") +
			(course != null ? " course=" + course + "," : "") +
			(courseArrangeList != null ? " courseArrangeList=" + courseArrangeList + "," : "") +
			"}";
	}

}