package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentEnrolmentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentEnrolmentId;

	private int degreeProgramId;

	private int semesterId;

	private int studentId;

	private String otherDetails;

	private StudentsEntity studentsEntity;

	private SemestersEntity semestersEntity;

	private DegreeProgramsEntity degreeProgramsEntity;

	private ArrayList<StudentEnrolmentCoursesEntity> studentEnrolmentCoursesList;

	public int getStudentEnrolmentId() {
		return studentEnrolmentId;
	}

	public void setStudentEnrolmentId(int studentEnrolmentId) {
		this.studentEnrolmentId = studentEnrolmentId;
	}

	public int getDegreeProgramId() {
		return degreeProgramId;
	}

	public void setDegreeProgramId(int degreeProgramId) {
		this.degreeProgramId = degreeProgramId;
	}

	public int getSemesterId() {
		return semesterId;
	}

	public void setSemesterId(int semesterId) {
		this.semesterId = semesterId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	public SemestersEntity getSemestersEntity() {
		return semestersEntity;
	}

	public void setSemestersEntity(SemestersEntity semestersEntity) {
		this.semestersEntity = semestersEntity;
	}

	public DegreeProgramsEntity getDegreeProgramsEntity() {
		return degreeProgramsEntity;
	}

	public void setDegreeProgramsEntity(DegreeProgramsEntity degreeProgramsEntity) {
		this.degreeProgramsEntity = degreeProgramsEntity;
	}

	public ArrayList<StudentEnrolmentCoursesEntity> getStudentEnrolmentCoursesList() {
		return studentEnrolmentCoursesList;
	}

	public void setStudentEnrolmentCoursesList(ArrayList<StudentEnrolmentCoursesEntity> studentEnrolmentCoursesList) {
		this.studentEnrolmentCoursesList = studentEnrolmentCoursesList;
	}

	@Override
	public String toString() {
		return "StudentEnrolmentEntity{" +
			(studentEnrolmentId != 0 ? "studentEnrolmentId=" + studentEnrolmentId + "," : "") +
			(degreeProgramId != 0 ? "degreeProgramId=" + degreeProgramId + "," : "") +
			(semesterId != 0 ? "semesterId=" + semesterId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			(semestersEntity != null ? " semestersEntity=" + semestersEntity + "," : "") +
			(degreeProgramsEntity != null ? " degreeProgramsEntity=" + degreeProgramsEntity + "," : "") +
			(studentEnrolmentCoursesList != null ? " studentEnrolmentCoursesList=" + studentEnrolmentCoursesList + "," : "") +
			"}";
	}

}