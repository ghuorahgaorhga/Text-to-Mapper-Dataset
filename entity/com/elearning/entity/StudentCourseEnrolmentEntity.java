package com.elearning.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentCourseEnrolmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int registrationId;

	private int studentId;

	private int courseId;

	private String dateOfEnrolment;

	private String dateOfCompletion;

	private StudentsEntity studentsEntity;

	private CoursesEntity coursesEntity;

	private ArrayList<StudentTestsTakenEntity> studentTestsTakenList;

	public int getRegistrationId() {
		return registrationId;
	}

	public void setRegistrationId(int registrationId) {
		this.registrationId = registrationId;
	}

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

	public String getDateOfEnrolment() {
		return dateOfEnrolment;
	}

	public void setDateOfEnrolment(String dateOfEnrolment) {
		this.dateOfEnrolment = dateOfEnrolment;
	}

	public String getDateOfCompletion() {
		return dateOfCompletion;
	}

	public void setDateOfCompletion(String dateOfCompletion) {
		this.dateOfCompletion = dateOfCompletion;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	public CoursesEntity getCoursesEntity() {
		return coursesEntity;
	}

	public void setCoursesEntity(CoursesEntity coursesEntity) {
		this.coursesEntity = coursesEntity;
	}

	public ArrayList<StudentTestsTakenEntity> getStudentTestsTakenList() {
		return studentTestsTakenList;
	}

	public void setStudentTestsTakenList(ArrayList<StudentTestsTakenEntity> studentTestsTakenList) {
		this.studentTestsTakenList = studentTestsTakenList;
	}

	@Override
	public String toString() {
		return "StudentCourseEnrolmentEntity{" +
			(registrationId != 0 ? "registrationId=" + registrationId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(dateOfEnrolment != null ? " dateOfEnrolment=" + dateOfEnrolment + "," : "") +
			(dateOfCompletion != null ? " dateOfCompletion=" + dateOfCompletion + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			(coursesEntity != null ? " coursesEntity=" + coursesEntity + "," : "") +
			(studentTestsTakenList != null ? " studentTestsTakenList=" + studentTestsTakenList + "," : "") +
			"}";
	}

}