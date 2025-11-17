package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String staffGender;

	private String staffName;

	private ArrayList<StaffDepartmentAssignmentsEntity> staffDepartmentAssignmentsList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getStaffGender() {
		return staffGender;
	}

	public void setStaffGender(String staffGender) {
		this.staffGender = staffGender;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public ArrayList<StaffDepartmentAssignmentsEntity> getStaffDepartmentAssignmentsList() {
		return staffDepartmentAssignmentsList;
	}

	public void setStaffDepartmentAssignmentsList(ArrayList<StaffDepartmentAssignmentsEntity> staffDepartmentAssignmentsList) {
		this.staffDepartmentAssignmentsList = staffDepartmentAssignmentsList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffGender != null ? " staffGender=" + staffGender + "," : "") +
			(staffName != null ? " staffName=" + staffName + "," : "") +
			(staffDepartmentAssignmentsList != null ? " staffDepartmentAssignmentsList=" + staffDepartmentAssignmentsList + "," : "") +
			"}";
	}

}