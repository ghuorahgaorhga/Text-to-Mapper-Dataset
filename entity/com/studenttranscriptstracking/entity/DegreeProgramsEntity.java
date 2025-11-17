package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DegreeProgramsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int degreeProgramId;

	private int departmentId;

	private String degreeSummaryName;

	private String degreeSummaryDescription;

	private String otherDetails;

	private DepartmentsEntity departmentsEntity;

	private ArrayList<StudentEnrolmentEntity> studentEnrolmentList;

	public int getDegreeProgramId() {
		return degreeProgramId;
	}

	public void setDegreeProgramId(int degreeProgramId) {
		this.degreeProgramId = degreeProgramId;
	}

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDegreeSummaryName() {
		return degreeSummaryName;
	}

	public void setDegreeSummaryName(String degreeSummaryName) {
		this.degreeSummaryName = degreeSummaryName;
	}

	public String getDegreeSummaryDescription() {
		return degreeSummaryDescription;
	}

	public void setDegreeSummaryDescription(String degreeSummaryDescription) {
		this.degreeSummaryDescription = degreeSummaryDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public DepartmentsEntity getDepartmentsEntity() {
		return departmentsEntity;
	}

	public void setDepartmentsEntity(DepartmentsEntity departmentsEntity) {
		this.departmentsEntity = departmentsEntity;
	}

	public ArrayList<StudentEnrolmentEntity> getStudentEnrolmentList() {
		return studentEnrolmentList;
	}

	public void setStudentEnrolmentList(ArrayList<StudentEnrolmentEntity> studentEnrolmentList) {
		this.studentEnrolmentList = studentEnrolmentList;
	}

	@Override
	public String toString() {
		return "DegreeProgramsEntity{" +
			(degreeProgramId != 0 ? "degreeProgramId=" + degreeProgramId + "," : "") +
			(departmentId != 0 ? "departmentId=" + departmentId + "," : "") +
			(degreeSummaryName != null ? " degreeSummaryName=" + degreeSummaryName + "," : "") +
			(degreeSummaryDescription != null ? " degreeSummaryDescription=" + degreeSummaryDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(departmentsEntity != null ? " departmentsEntity=" + departmentsEntity + "," : "") +
			(studentEnrolmentList != null ? " studentEnrolmentList=" + studentEnrolmentList + "," : "") +
			"}";
	}

}