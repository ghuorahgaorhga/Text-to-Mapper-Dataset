package com.credoctrackingdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RolesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String roleCode;

	private String roleName;

	private String roleDescription;

	private ArrayList<EmployeesEntity> employeesList;

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public String getRoleDescription() {
		return roleDescription;
	}

	public void setRoleDescription(String roleDescription) {
		this.roleDescription = roleDescription;
	}

	public ArrayList<EmployeesEntity> getEmployeesList() {
		return employeesList;
	}

	public void setEmployeesList(ArrayList<EmployeesEntity> employeesList) {
		this.employeesList = employeesList;
	}

	@Override
	public String toString() {
		return "RolesEntity{" +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(roleName != null ? " roleName=" + roleName + "," : "") +
			(roleDescription != null ? " roleDescription=" + roleDescription + "," : "") +
			(employeesList != null ? " employeesList=" + employeesList + "," : "") +
			"}";
	}

}