package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefEventTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String eventTypeCode;

	private String eventTypeDescription;

	private ArrayList<StudentEventsEntity> studentEventsList;

	public String getEventTypeCode() {
		return eventTypeCode;
	}

	public void setEventTypeCode(String eventTypeCode) {
		this.eventTypeCode = eventTypeCode;
	}

	public String getEventTypeDescription() {
		return eventTypeDescription;
	}

	public void setEventTypeDescription(String eventTypeDescription) {
		this.eventTypeDescription = eventTypeDescription;
	}

	public ArrayList<StudentEventsEntity> getStudentEventsList() {
		return studentEventsList;
	}

	public void setStudentEventsList(ArrayList<StudentEventsEntity> studentEventsList) {
		this.studentEventsList = studentEventsList;
	}

	@Override
	public String toString() {
		return "RefEventTypesEntity{" +
			(eventTypeCode != null ? " eventTypeCode=" + eventTypeCode + "," : "") +
			(eventTypeDescription != null ? " eventTypeDescription=" + eventTypeDescription + "," : "") +
			(studentEventsList != null ? " studentEventsList=" + studentEventsList + "," : "") +
			"}";
	}

}