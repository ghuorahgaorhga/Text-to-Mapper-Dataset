package com.college2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CourseEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String courseId;

	private String title;

	private String deptName;

	private Double credits;

	private DepartmentEntity departmentEntity;

	private ArrayList<SectionEntity> sectionList;

	private ArrayList<CourseEntity> courseList;

	public String getCourseId() {
		return courseId;
	}

	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public Double getCredits() {
		return credits;
	}

	public void setCredits(Double credits) {
		this.credits = credits;
	}

	public DepartmentEntity getDepartmentEntity() {
		return departmentEntity;
	}

	public void setDepartmentEntity(DepartmentEntity departmentEntity) {
		this.departmentEntity = departmentEntity;
	}

	public ArrayList<SectionEntity> getSectionList() {
		return sectionList;
	}

	public void setSectionList(ArrayList<SectionEntity> sectionList) {
		this.sectionList = sectionList;
	}

	public ArrayList<CourseEntity> getCourseList() {
		return courseList;
	}

	public void setCourseList(ArrayList<CourseEntity> courseList) {
		this.courseList = courseList;
	}

	@Override
	public String toString() {
		return "CourseEntity{" +
			(courseId != null ? " courseId=" + courseId + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(deptName != null ? " deptName=" + deptName + "," : "") +
			(credits != null ? " credits=" + credits + "," : "") +
			(departmentEntity != null ? " departmentEntity=" + departmentEntity + "," : "") +
			(sectionList != null ? " sectionList=" + sectionList + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			"}";
	}

}