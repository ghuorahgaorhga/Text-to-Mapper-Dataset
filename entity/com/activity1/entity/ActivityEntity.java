package com.activity1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ActivityEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int actid;

	private String activityName;

	private ArrayList<StudentEntity> studentList;

	private ArrayList<FacultyEntity> facultyList;

	public int getActid() {
		return actid;
	}

	public void setActid(int actid) {
		this.actid = actid;
	}

	public String getActivityName() {
		return activityName;
	}

	public void setActivityName(String activityName) {
		this.activityName = activityName;
	}

	public ArrayList<StudentEntity> getStudentList() {
		return studentList;
	}

	public void setStudentList(ArrayList<StudentEntity> studentList) {
		this.studentList = studentList;
	}

	public ArrayList<FacultyEntity> getFacultyList() {
		return facultyList;
	}

	public void setFacultyList(ArrayList<FacultyEntity> facultyList) {
		this.facultyList = facultyList;
	}

	@Override
	public String toString() {
		return "ActivityEntity{" +
			(actid != 0 ? "actid=" + actid + "," : "") +
			(activityName != null ? " activityName=" + activityName + "," : "") +
			(studentList != null ? " studentList=" + studentList + "," : "") +
			(facultyList != null ? " facultyList=" + facultyList + "," : "") +
			"}";
	}

}