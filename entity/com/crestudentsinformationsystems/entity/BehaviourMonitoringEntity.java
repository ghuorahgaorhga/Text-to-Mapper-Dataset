package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class BehaviourMonitoringEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int behaviourMonitoringId;

	private int studentId;

	private String behaviourMonitoringDetails;

	private StudentsEntity studentsEntity;

	public int getBehaviourMonitoringId() {
		return behaviourMonitoringId;
	}

	public void setBehaviourMonitoringId(int behaviourMonitoringId) {
		this.behaviourMonitoringId = behaviourMonitoringId;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getBehaviourMonitoringDetails() {
		return behaviourMonitoringDetails;
	}

	public void setBehaviourMonitoringDetails(String behaviourMonitoringDetails) {
		this.behaviourMonitoringDetails = behaviourMonitoringDetails;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "BehaviourMonitoringEntity{" +
			(behaviourMonitoringId != 0 ? "behaviourMonitoringId=" + behaviourMonitoringId + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(behaviourMonitoringDetails != null ? " behaviourMonitoringDetails=" + behaviourMonitoringDetails + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}