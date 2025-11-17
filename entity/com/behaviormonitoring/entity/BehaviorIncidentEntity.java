package com.behaviormonitoring.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class BehaviorIncidentEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int incidentId;

	private String incidentTypeCode;

	private int studentId;

	private String dateIncidentStart;

	private String dateIncidentEnd;

	private String incidentSummary;

	private String recommendations;

	private String otherDetails;

	private StudentsEntity studentsEntity;

	private RefIncidentTypeEntity refIncidentTypeEntity;

	private ArrayList<StudentsEntity> studentsList;

	private ArrayList<DetentionEntity> detentionList;

	public int getIncidentId() {
		return incidentId;
	}

	public void setIncidentId(int incidentId) {
		this.incidentId = incidentId;
	}

	public String getIncidentTypeCode() {
		return incidentTypeCode;
	}

	public void setIncidentTypeCode(String incidentTypeCode) {
		this.incidentTypeCode = incidentTypeCode;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateIncidentStart() {
		return dateIncidentStart;
	}

	public void setDateIncidentStart(String dateIncidentStart) {
		this.dateIncidentStart = dateIncidentStart;
	}

	public String getDateIncidentEnd() {
		return dateIncidentEnd;
	}

	public void setDateIncidentEnd(String dateIncidentEnd) {
		this.dateIncidentEnd = dateIncidentEnd;
	}

	public String getIncidentSummary() {
		return incidentSummary;
	}

	public void setIncidentSummary(String incidentSummary) {
		this.incidentSummary = incidentSummary;
	}

	public String getRecommendations() {
		return recommendations;
	}

	public void setRecommendations(String recommendations) {
		this.recommendations = recommendations;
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

	public RefIncidentTypeEntity getRefIncidentTypeEntity() {
		return refIncidentTypeEntity;
	}

	public void setRefIncidentTypeEntity(RefIncidentTypeEntity refIncidentTypeEntity) {
		this.refIncidentTypeEntity = refIncidentTypeEntity;
	}

	public ArrayList<StudentsEntity> getStudentsList() {
		return studentsList;
	}

	public void setStudentsList(ArrayList<StudentsEntity> studentsList) {
		this.studentsList = studentsList;
	}

	public ArrayList<DetentionEntity> getDetentionList() {
		return detentionList;
	}

	public void setDetentionList(ArrayList<DetentionEntity> detentionList) {
		this.detentionList = detentionList;
	}

	@Override
	public String toString() {
		return "BehaviorIncidentEntity{" +
			(incidentId != 0 ? "incidentId=" + incidentId + "," : "") +
			(incidentTypeCode != null ? " incidentTypeCode=" + incidentTypeCode + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateIncidentStart != null ? " dateIncidentStart=" + dateIncidentStart + "," : "") +
			(dateIncidentEnd != null ? " dateIncidentEnd=" + dateIncidentEnd + "," : "") +
			(incidentSummary != null ? " incidentSummary=" + incidentSummary + "," : "") +
			(recommendations != null ? " recommendations=" + recommendations + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			(refIncidentTypeEntity != null ? " refIncidentTypeEntity=" + refIncidentTypeEntity + "," : "") +
			(studentsList != null ? " studentsList=" + studentsList + "," : "") +
			(detentionList != null ? " detentionList=" + detentionList + "," : "") +
			"}";
	}

}