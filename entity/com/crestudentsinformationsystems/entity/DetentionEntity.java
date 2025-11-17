package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class DetentionEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int detentionId;

	private String detentionTypeCode;

	private int studentId;

	private String datetimeDetentionStart;

	private String datetimeDetentionEnd;

	private String detentionSummary;

	private String otherDetails;

	private RefDetentionTypeEntity refDetentionTypeEntity;

	private StudentsEntity studentsEntity;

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

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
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

	public RefDetentionTypeEntity getRefDetentionTypeEntity() {
		return refDetentionTypeEntity;
	}

	public void setRefDetentionTypeEntity(RefDetentionTypeEntity refDetentionTypeEntity) {
		this.refDetentionTypeEntity = refDetentionTypeEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "DetentionEntity{" +
			(detentionId != 0 ? "detentionId=" + detentionId + "," : "") +
			(detentionTypeCode != null ? " detentionTypeCode=" + detentionTypeCode + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(datetimeDetentionStart != null ? " datetimeDetentionStart=" + datetimeDetentionStart + "," : "") +
			(datetimeDetentionEnd != null ? " datetimeDetentionEnd=" + datetimeDetentionEnd + "," : "") +
			(detentionSummary != null ? " detentionSummary=" + detentionSummary + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(refDetentionTypeEntity != null ? " refDetentionTypeEntity=" + refDetentionTypeEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}