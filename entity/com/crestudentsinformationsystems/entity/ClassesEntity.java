package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class ClassesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int classId;

	private int studentId;

	private int teacherId;

	private String classDetails;

	private TeachersEntity teachersEntity;

	private StudentsEntity studentsEntity;

	public int getClassId() {
		return classId;
	}

	public void setClassId(int classId) {
		this.classId = classId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public String getClassDetails() {
		return classDetails;
	}

	public void setClassDetails(String classDetails) {
		this.classDetails = classDetails;
	}

	public TeachersEntity getTeachersEntity() {
		return teachersEntity;
	}

	public void setTeachersEntity(TeachersEntity teachersEntity) {
		this.teachersEntity = teachersEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "ClassesEntity{" +
			(classId != 0 ? "classId=" + classId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(classDetails != null ? " classDetails=" + classDetails + "," : "") +
			(teachersEntity != null ? " teachersEntity=" + teachersEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}