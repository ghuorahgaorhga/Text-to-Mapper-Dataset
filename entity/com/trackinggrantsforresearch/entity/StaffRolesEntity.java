package com.trackinggrantsforresearch.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffRolesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String roleCode;

	private String roleDescription;

	private ArrayList<ProjectStaffEntity> projectStaffList;

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getRoleDescription() {
		return roleDescription;
	}

	public void setRoleDescription(String roleDescription) {
		this.roleDescription = roleDescription;
	}

	public ArrayList<ProjectStaffEntity> getProjectStaffList() {
		return projectStaffList;
	}

	public void setProjectStaffList(ArrayList<ProjectStaffEntity> projectStaffList) {
		this.projectStaffList = projectStaffList;
	}

	@Override
	public String toString() {
		return "StaffRolesEntity{" +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(roleDescription != null ? " roleDescription=" + roleDescription + "," : "") +
			(projectStaffList != null ? " projectStaffList=" + projectStaffList + "," : "") +
			"}";
	}

}