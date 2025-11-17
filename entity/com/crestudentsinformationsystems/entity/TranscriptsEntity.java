package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class TranscriptsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int transcriptId;

	private int studentId;

	private String dateOfTranscript;

	private String transcriptDetails;

	private StudentsEntity studentsEntity;

	public int getTranscriptId() {
		return transcriptId;
	}

	public void setTranscriptId(int transcriptId) {
		this.transcriptId = transcriptId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateOfTranscript() {
		return dateOfTranscript;
	}

	public void setDateOfTranscript(String dateOfTranscript) {
		this.dateOfTranscript = dateOfTranscript;
	}

	public String getTranscriptDetails() {
		return transcriptDetails;
	}

	public void setTranscriptDetails(String transcriptDetails) {
		this.transcriptDetails = transcriptDetails;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "TranscriptsEntity{" +
			(transcriptId != 0 ? "transcriptId=" + transcriptId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateOfTranscript != null ? " dateOfTranscript=" + dateOfTranscript + "," : "") +
			(transcriptDetails != null ? " transcriptDetails=" + transcriptDetails + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}