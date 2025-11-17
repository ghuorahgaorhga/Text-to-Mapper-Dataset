package com.studentassessment.entity;

import java.io.Serializable;

public class StudentCourseRegistrationsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int courseId;

	private String registrationDate;

	private CoursesEntity coursesEntity;

	private StudentsEntity studentsEntity;

	private StudentCourseAttendanceEntity studentCourseAttendanceEntity;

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

	public String getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}

	public CoursesEntity getCoursesEntity() {
		return coursesEntity;
	}

	public void setCoursesEntity(CoursesEntity coursesEntity) {
		this.coursesEntity = coursesEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	public StudentCourseAttendanceEntity getStudentCourseAttendanceEntity() {
		return studentCourseAttendanceEntity;
	}

	public void setStudentCourseAttendanceEntity(StudentCourseAttendanceEntity studentCourseAttendanceEntity) {
		this.studentCourseAttendanceEntity = studentCourseAttendanceEntity;
	}

	@Override
	public String toString() {
		return "StudentCourseRegistrationsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(registrationDate != null ? " registrationDate=" + registrationDate + "," : "") +
			(coursesEntity != null ? " coursesEntity=" + coursesEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			(studentCourseAttendanceEntity != null ? " studentCourseAttendanceEntity=" + studentCourseAttendanceEntity + "," : "") +
			"}";
	}

}