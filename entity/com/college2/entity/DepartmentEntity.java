package com.college2.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String deptName;

	private String building;

	private Double budget;

	private ArrayList<CourseEntity> courseList;

	private ArrayList<InstructorEntity> instructorList;

	private ArrayList<StudentEntity> studentList;

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getBuilding() {
		return building;
	}

	public void setBuilding(String building) {
		this.building = building;
	}

	public Double getBudget() {
		return budget;
	}

	public void setBudget(Double budget) {
		this.budget = budget;
	}

	public ArrayList<CourseEntity> getCourseList() {
		return courseList;
	}

	public void setCourseList(ArrayList<CourseEntity> courseList) {
		this.courseList = courseList;
	}

	public ArrayList<InstructorEntity> getInstructorList() {
		return instructorList;
	}

	public void setInstructorList(ArrayList<InstructorEntity> instructorList) {
		this.instructorList = instructorList;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	@Override
	public String toString() {
		return "DepartmentEntity{" +
			(deptName != null ? " deptName=" + deptName + "," : "") +
			(building != null ? " building=" + building + "," : "") +
			(budget != null ? " budget=" + budget + "," : "") +
			(courseList != null ? " courseList=" + courseList + "," : "") +
			(instructorList != null ? " instructorList=" + instructorList + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			"}";
	}

}