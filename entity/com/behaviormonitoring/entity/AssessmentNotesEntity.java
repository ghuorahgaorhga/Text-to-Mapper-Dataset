package com.behaviormonitoring.entity;

import java.io.Serializable;

public class AssessmentNotesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int notesId;

	private int studentId;

	private int teacherId;

	private String dateOfNotes;

	private String textOfNotes;

	private String otherDetails;

	private TeachersEntity teachersEntity;

	private StudentsEntity studentsEntity;

	public int getNotesId() {
		return notesId;
	}

	public void setNotesId(int notesId) {
		this.notesId = notesId;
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

	public String getDateOfNotes() {
		return dateOfNotes;
	}

	public void setDateOfNotes(String dateOfNotes) {
		this.dateOfNotes = dateOfNotes;
	}

	public String getTextOfNotes() {
		return textOfNotes;
	}

	public void setTextOfNotes(String textOfNotes) {
		this.textOfNotes = textOfNotes;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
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
		return "AssessmentNotesEntity{" +
			(notesId != 0 ? "notesId=" + notesId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(dateOfNotes != null ? " dateOfNotes=" + dateOfNotes + "," : "") +
			(textOfNotes != null ? " textOfNotes=" + textOfNotes + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(teachersEntity != null ? " teachersEntity=" + teachersEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}