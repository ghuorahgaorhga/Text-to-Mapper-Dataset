package com.behaviormonitoring.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DetentionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int detentionId;

	private String detentionTypeCode;

	private int teacherId;

	private String datetimeDetentionStart;

	private String datetimeDetentionEnd;

	private String detentionSummary;

	private String otherDetails;

	private TeachersEntity teachersEntity;

	private RefDetentionTypeEntity refDetentionTypeEntity;

	private ArrayList<StudentsEntity> studentsList;

	private ArrayList<BehaviorIncidentEntity> behaviorIncidentList;

	public int getDetentionId() {
		return detentionId;
	}

	public void setDetentionId(int detentionId) {
		this.detentionId = detentionId;
	}

	public String getDetentionTypeCode() {
		return detentionTypeCode;
	}

	public void setDetentionTypeCode(String detentionTypeCode) {
		this.detentionTypeCode = detentionTypeCode;
	}

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public String getDatetimeDetentionStart() {
		return datetimeDetentionStart;
	}

	public void setDatetimeDetentionStart(String datetimeDetentionStart) {
		this.datetimeDetentionStart = datetimeDetentionStart;
	}

	public String getDatetimeDetentionEnd() {
		return datetimeDetentionEnd;
	}

	public void setDatetimeDetentionEnd(String datetimeDetentionEnd) {
		this.datetimeDetentionEnd = datetimeDetentionEnd;
	}

	public String getDetentionSummary() {
		return detentionSummary;
	}

	public void setDetentionSummary(String detentionSummary) {
		this.detentionSummary = detentionSummary;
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

	public RefDetentionTypeEntity getRefDetentionTypeEntity() {
		return refDetentionTypeEntity;
	}

	public void setRefDetentionTypeEntity(RefDetentionTypeEntity refDetentionTypeEntity) {
		this.refDetentionTypeEntity = refDetentionTypeEntity;
	}

	public ArrayList<StudentsEntity> getStudentsList() {
		return studentsList;
	}

	public void setStudentsList(ArrayList<StudentsEntity> studentsList) {
		this.studentsList = studentsList;
	}

	public ArrayList<BehaviorIncidentEntity> getBehaviorIncidentList() {
		return behaviorIncidentList;
	}

	public void setBehaviorIncidentList(ArrayList<BehaviorIncidentEntity> behaviorIncidentList) {
		this.behaviorIncidentList = behaviorIncidentList;
	}

	@Override
	public String toString() {
		return "DetentionEntity{" +
			(detentionId != 0 ? "detentionId=" + detentionId + "," : "") +
			(detentionTypeCode != null ? " detentionTypeCode=" + detentionTypeCode + "," : "") +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(datetimeDetentionStart != null ? " datetimeDetentionStart=" + datetimeDetentionStart + "," : "") +
			(datetimeDetentionEnd != null ? " datetimeDetentionEnd=" + datetimeDetentionEnd + "," : "") +
			(detentionSummary != null ? " detentionSummary=" + detentionSummary + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(teachersEntity != null ? " teachersEntity=" + teachersEntity + "," : "") +
			(refDetentionTypeEntity != null ? " refDetentionTypeEntity=" + refDetentionTypeEntity + "," : "") +
			(studentsList != null ? " studentsList=" + studentsList + "," : "") +
			(behaviorIncidentList != null ? " behaviorIncidentList=" + behaviorIncidentList + "," : "") +
			"}";
	}

}