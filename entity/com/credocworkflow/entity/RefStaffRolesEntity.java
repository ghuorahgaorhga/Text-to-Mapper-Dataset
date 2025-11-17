package com.credocworkflow.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefStaffRolesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String staffRoleCode;

	private String staffRoleDescription;

	private ArrayList<StaffInProcessesEntity> staffInProcessesList;

	public String getStaffRoleCode() {
		return staffRoleCode;
	}

	public void setStaffRoleCode(String staffRoleCode) {
		this.staffRoleCode = staffRoleCode;
	}

	public String getStaffRoleDescription() {
		return staffRoleDescription;
	}

	public void setStaffRoleDescription(String staffRoleDescription) {
		this.staffRoleDescription = staffRoleDescription;
	}

	public ArrayList<StaffInProcessesEntity> getStaffInProcessesList() {
		return staffInProcessesList;
	}

	public void setStaffInProcessesList(ArrayList<StaffInProcessesEntity> staffInProcessesList) {
		this.staffInProcessesList = staffInProcessesList;
	}

	@Override
	public String toString() {
		return "RefStaffRolesEntity{" +
			(staffRoleCode != null ? " staffRoleCode=" + staffRoleCode + "," : "") +
			(staffRoleDescription != null ? " staffRoleDescription=" + staffRoleDescription + "," : "") +
			(staffInProcessesList != null ? " staffInProcessesList=" + staffInProcessesList + "," : "") +
			"}";
	}

}