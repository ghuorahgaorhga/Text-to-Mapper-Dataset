package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class StudentEventsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int eventId;

	private String eventTypeCode;

	private int studentId;

	private String eventDate;

	private String otherDetails;

	private RefEventTypesEntity refEventTypesEntity;

	private StudentsEntity studentsEntity;

	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	public String getEventTypeCode() {
		return eventTypeCode;
	}

	public void setEventTypeCode(String eventTypeCode) {
		this.eventTypeCode = eventTypeCode;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getEventDate() {
		return eventDate;
	}

	public void setEventDate(String eventDate) {
		this.eventDate = eventDate;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RefEventTypesEntity getRefEventTypesEntity() {
		return refEventTypesEntity;
	}

	public void setRefEventTypesEntity(RefEventTypesEntity refEventTypesEntity) {
		this.refEventTypesEntity = refEventTypesEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "StudentEventsEntity{" +
			(eventId != 0 ? "eventId=" + eventId + "," : "") +
			(eventTypeCode != null ? " eventTypeCode=" + eventTypeCode + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(eventDate != null ? " eventDate=" + eventDate + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refEventTypesEntity != null ? " refEventTypesEntity=" + refEventTypesEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}