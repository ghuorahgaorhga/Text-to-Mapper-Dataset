package com.behaviormonitoring.entity;

import java.io.Serializable;

public class StudentsInDetentionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int detentionId;

	private int incidentId;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getDetentionId() {
		return detentionId;
	}

	public void setDetentionId(int detentionId) {
		this.detentionId = detentionId;
	}

	public int getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(int incidentId) {
		this.incidentId = incidentId;
	}

	@Override
	public String toString() {
		return "StudentsInDetentionEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(detentionId != 0 ? "detentionId=" + detentionId + "," : "") +
			(incidentId != 0 ? "incidentId=" + incidentId + "," : "") +
			"}";
	}

}