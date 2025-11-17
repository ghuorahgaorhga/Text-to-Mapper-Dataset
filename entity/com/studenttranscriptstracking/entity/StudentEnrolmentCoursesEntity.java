package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentEnrolmentCoursesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentCourseId;

	private int courseId;

	private int studentEnrolmentId;

	private StudentEnrolmentEntity studentEnrolmentEntity;

	private CoursesEntity coursesEntity;

	private ArrayList<TranscriptsEntity> transcriptsList;

	public int getStudentCourseId() {
		return studentCourseId;
	}

	public void setStudentCourseId(int studentCourseId) {
		this.studentCourseId = studentCourseId;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public int getStudentEnrolmentId() {
		return studentEnrolmentId;
	}

	public void setStudentEnrolmentId(int studentEnrolmentId) {
		this.studentEnrolmentId = studentEnrolmentId;
	}

	public StudentEnrolmentEntity getStudentEnrolmentEntity() {
		return studentEnrolmentEntity;
	}

	public void setStudentEnrolmentEntity(StudentEnrolmentEntity studentEnrolmentEntity) {
		this.studentEnrolmentEntity = studentEnrolmentEntity;
	}

	public CoursesEntity getCoursesEntity() {
		return coursesEntity;
	}

	public void setCoursesEntity(CoursesEntity coursesEntity) {
		this.coursesEntity = coursesEntity;
	}

	public ArrayList<TranscriptsEntity> getTranscriptsList() {
		return transcriptsList;
	}

	public void setTranscriptsList(ArrayList<TranscriptsEntity> transcriptsList) {
		this.transcriptsList = transcriptsList;
	}

	@Override
	public String toString() {
		return "StudentEnrolmentCoursesEntity{" +
			(studentCourseId != 0 ? "studentCourseId=" + studentCourseId + "," : "") +
			(courseId != 0 ? "courseId=" + courseId + "," : "") +
			(studentEnrolmentId != 0 ? "studentEnrolmentId=" + studentEnrolmentId + "," : "") +
			(studentEnrolmentEntity != null ? " studentEnrolmentEntity=" + studentEnrolmentEntity + "," : "") +
			(coursesEntity != null ? " coursesEntity=" + coursesEntity + "," : "") +
			(transcriptsList != null ? " transcriptsList=" + transcriptsList + "," : "") +
			"}";
	}

}