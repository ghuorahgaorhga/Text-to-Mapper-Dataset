package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int departmentId;

	private String departmentName;

	private String departmentDescription;

	private String otherDetails;

	private ArrayList<DegreeProgramsEntity> degreeProgramsList;

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentDescription() {
		return departmentDescription;
	}

	public void setDepartmentDescription(String departmentDescription) {
		this.departmentDescription = departmentDescription;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public ArrayList<DegreeProgramsEntity> getDegreeProgramsList() {
		return degreeProgramsList;
	}

	public void setDegreeProgramsList(ArrayList<DegreeProgramsEntity> degreeProgramsList) {
		this.degreeProgramsList = degreeProgramsList;
	}

	@Override
	public String toString() {
		return "DepartmentsEntity{" +
			(departmentId != 0 ? "departmentId=" + departmentId + "," : "") +
			(departmentName != null ? " departmentName=" + departmentName + "," : "") +
			(departmentDescription != null ? " departmentDescription=" + departmentDescription + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(degreeProgramsList != null ? " degreeProgramsList=" + degreeProgramsList + "," : "") +
			"}";
	}

}