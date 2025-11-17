package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeachersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teacherId;

	private String teacherDetails;

	private ArrayList<ClassesEntity> classesList;

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public String getTeacherDetails() {
		return teacherDetails;
	}

	public void setTeacherDetails(String teacherDetails) {
		this.teacherDetails = teacherDetails;
	}

	public ArrayList<ClassesEntity> getClassesList() {
		return classesList;
	}

	public void setClassesList(ArrayList<ClassesEntity> classesList) {
		this.classesList = classesList;
	}

	@Override
	public String toString() {
		return "TeachersEntity{" +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(teacherDetails != null ? " teacherDetails=" + teacherDetails + "," : "") +
			(classesList != null ? " classesList=" + classesList + "," : "") +
			"}";
	}

}