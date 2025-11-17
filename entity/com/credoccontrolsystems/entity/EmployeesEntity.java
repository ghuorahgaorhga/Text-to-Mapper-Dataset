package com.credoccontrolsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeId;

	private String roleCode;

	private String employeeName;

	private String otherDetails;

	private RolesEntity rolesEntity;

	private ArrayList<DraftCopiesEntity> draftCopiesList;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public RolesEntity getRolesEntity() {
		return rolesEntity;
	}

	public void setRolesEntity(RolesEntity rolesEntity) {
		this.rolesEntity = rolesEntity;
	}

	public ArrayList<DraftCopiesEntity> getDraftCopiesList() {
		return draftCopiesList;
	}

	public void setDraftCopiesList(ArrayList<DraftCopiesEntity> draftCopiesList) {
		this.draftCopiesList = draftCopiesList;
	}

	@Override
	public String toString() {
		return "EmployeesEntity{" +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(employeeName != null ? " employeeName=" + employeeName + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(rolesEntity != null ? " rolesEntity=" + rolesEntity + "," : "") +
			(draftCopiesList != null ? " draftCopiesList=" + draftCopiesList + "," : "") +
			"}";
	}

}