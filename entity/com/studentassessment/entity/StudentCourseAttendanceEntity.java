package com.studentassessment.entity;

import java.io.Serializable;

public class StudentCourseAttendanceEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int courseId;

	private String dateOfAttendance;

	private StudentCourseRegistrationsEntity studentCourseRegistrationsEntity;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getDateOfAttendance() {
		return dateOfAttendance;
	}

	public void setDateOfAttendance(String dateOfAttendance) {
		this.dateOfAttendance = dateOfAttendance;
	}

	public StudentCourseRegistrationsEntity getStudentCourseRegistrationsEntity() {
		return studentCourseRegistrationsEntity;
	}

	public void setStudentCourseRegistrationsEntity(StudentCourseRegistrationsEntity studentCourseRegistrationsEntity) {
		this.studentCourseRegistrationsEntity = studentCourseRegistrationsEntity;
	}

	@Override
	public String toString() {
		return "StudentCourseAttendanceEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(dateOfAttendance != null ? " dateOfAttendance=" + dateOfAttendance + "," : "") +
			(studentCourseRegistrationsEntity != null ? " studentCourseRegistrationsEntity=" + studentCourseRegistrationsEntity + "," : "") +
			"}";
	}

}