package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TranscriptsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int transcriptId;

	private String transcriptDate;

	private String otherDetails;

	private ArrayList<StudentEnrolmentCoursesEntity> studentEnrolmentCoursesList;

	public int getTranscriptId() {
		return transcriptId;
	}

	public void setTranscriptId(int transcriptId) {
		this.transcriptId = transcriptId;
	}

	public String getTranscriptDate() {
		return transcriptDate;
	}

	public void setTranscriptDate(String transcriptDate) {
		this.transcriptDate = transcriptDate;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<StudentEnrolmentCoursesEntity> getStudentEnrolmentCoursesList() {
		return studentEnrolmentCoursesList;
	}

	public void setStudentEnrolmentCoursesList(ArrayList<StudentEnrolmentCoursesEntity> studentEnrolmentCoursesList) {
		this.studentEnrolmentCoursesList = studentEnrolmentCoursesList;
	}

	@Override
	public String toString() {
		return "TranscriptsEntity{" +
			(transcriptId != 0 ? "transcriptId=" + transcriptId + "," : "") +
			(transcriptDate != null ? " transcriptDate=" + transcriptDate + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentEnrolmentCoursesList != null ? " studentEnrolmentCoursesList=" + studentEnrolmentCoursesList + "," : "") +
			"}";
	}

}