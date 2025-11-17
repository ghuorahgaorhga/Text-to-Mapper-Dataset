package com.studenttranscriptstracking.entity;

import java.io.Serializable;

public class TranscriptContentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentCourseId;

	private int transcriptId;

	public int getStudentCourseId() {
		return studentCourseId;
	}

	public void setStudentCourseId(int studentCourseId) {
		this.studentCourseId = studentCourseId;
	}

	public int getTranscriptId() {
		return transcriptId;
	}

	public void setTranscriptId(int transcriptId) {
		this.transcriptId = transcriptId;
	}

	@Override
	public String toString() {
		return "TranscriptContentsEntity{" +
			(studentCourseId != 0 ? "studentCourseId=" + studentCourseId + "," : "") +
			(transcriptId != 0 ? "transcriptId=" + transcriptId + "," : "") +
			"}";
	}

}