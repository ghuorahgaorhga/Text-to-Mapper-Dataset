package com.departmentstore.entity;

import java.io.Serializable;

public class StaffDepartmentAssignmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private int departmentId;

	private String dateAssignedFrom;

	private String jobTitleCode;

	private String dateAssignedTo;

	private StaffEntity staffEntity;

	private DepartmentsEntity departmentsEntity;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDateAssignedFrom() {
		return dateAssignedFrom;
	}

	public void setDateAssignedFrom(String dateAssignedFrom) {
		this.dateAssignedFrom = dateAssignedFrom;
	}

	public String getJobTitleCode() {
		return jobTitleCode;
	}

	public void setJobTitleCode(String jobTitleCode) {
		this.jobTitleCode = jobTitleCode;
	}

	public String getDateAssignedTo() {
		return dateAssignedTo;
	}

	public void setDateAssignedTo(String dateAssignedTo) {
		this.dateAssignedTo = dateAssignedTo;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	public DepartmentsEntity getDepartmentsEntity() {
		return departmentsEntity;
	}

	public void setDepartmentsEntity(DepartmentsEntity departmentsEntity) {
		this.departmentsEntity = departmentsEntity;
	}

	@Override
	public String toString() {
		return "StaffDepartmentAssignmentsEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(departmentId != 0 ? "departmentId=" + departmentId + "," : "") +
			(dateAssignedFrom != null ? " dateAssignedFrom=" + dateAssignedFrom + "," : "") +
			(jobTitleCode != null ? " jobTitleCode=" + jobTitleCode + "," : "") +
			(dateAssignedTo != null ? " dateAssignedTo=" + dateAssignedTo + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			(departmentsEntity != null ? " departmentsEntity=" + departmentsEntity + "," : "") +
			"}";
	}

}