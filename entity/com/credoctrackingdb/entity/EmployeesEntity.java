package com.credoctrackingdb.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeId;

	private String roleCode;

	private String employeeName;

	private String genderMfu;

	private String dateOfBirth;

	private String otherDetails;

	private RolesEntity rolesEntity;

	private ArrayList<DocumentsToBeDestroyedEntity> documentsToBeDestroyedList;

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

	public String getGenderMfu() {
		return genderMfu;
	}

	public void setGenderMfu(String genderMfu) {
		this.genderMfu = genderMfu;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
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

	public ArrayList<DocumentsToBeDestroyedEntity> getDocumentsToBeDestroyedList() {
		return documentsToBeDestroyedList;
	}

	public void setDocumentsToBeDestroyedList(ArrayList<DocumentsToBeDestroyedEntity> documentsToBeDestroyedList) {
		this.documentsToBeDestroyedList = documentsToBeDestroyedList;
	}

	@Override
	public String toString() {
		return "EmployeesEntity{" +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(employeeName != null ? " employeeName=" + employeeName + "," : "") +
			(genderMfu != null ? " genderMfu=" + genderMfu + "," : "") +
			(dateOfBirth != null ? " dateOfBirth=" + dateOfBirth + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(rolesEntity != null ? " rolesEntity=" + rolesEntity + "," : "") +
			(documentsToBeDestroyedList != null ? " documentsToBeDestroyedList=" + documentsToBeDestroyedList + "," : "") +
			"}";
	}

}