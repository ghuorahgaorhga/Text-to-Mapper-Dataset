package com.elearning.entity;

import java.io.Serializable;

public class StudentTestsTakenEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int registrationId;

	private String dateTestTaken;

	private String testResult;

	private StudentCourseEnrolmentEntity studentCourseEnrolmentEntity;

	public int getRegistrationId() {
		return registrationId;
	}

	public void setRegistrationId(int registrationId) {
		this.registrationId = registrationId;
	}

	public String getDateTestTaken() {
		return dateTestTaken;
	}

	public void setDateTestTaken(String dateTestTaken) {
		this.dateTestTaken = dateTestTaken;
	}

	public String getTestResult() {
		return testResult;
	}

	public void setTestResult(String testResult) {
		this.testResult = testResult;
	}

	public StudentCourseEnrolmentEntity getStudentCourseEnrolmentEntity() {
		return studentCourseEnrolmentEntity;
	}

	public void setStudentCourseEnrolmentEntity(StudentCourseEnrolmentEntity studentCourseEnrolmentEntity) {
		this.studentCourseEnrolmentEntity = studentCourseEnrolmentEntity;
	}

	@Override
	public String toString() {
		return "StudentTestsTakenEntity{" +
			(registrationId != 0 ? "registrationId=" + registrationId + "," : "") +
			(dateTestTaken != null ? " dateTestTaken=" + dateTestTaken + "," : "") +
			(testResult != null ? " testResult=" + testResult + "," : "") +
			(studentCourseEnrolmentEntity != null ? " studentCourseEnrolmentEntity=" + studentCourseEnrolmentEntity + "," : "") +
			"}";
	}

}