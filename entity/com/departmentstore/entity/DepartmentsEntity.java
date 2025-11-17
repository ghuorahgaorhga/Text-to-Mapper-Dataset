package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int departmentId;

	private int deptStoreId;

	private String departmentName;

	private DepartmentStoresEntity departmentStoresEntity;

	private ArrayList<StaffDepartmentAssignmentsEntity> staffDepartmentAssignmentsList;

	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public int getDeptStoreId() {
		return deptStoreId;
	}

	public void setDeptStoreId(int deptStoreId) {
		this.deptStoreId = deptStoreId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public DepartmentStoresEntity getDepartmentStoresEntity() {
		return departmentStoresEntity;
	}

	public void setDepartmentStoresEntity(DepartmentStoresEntity departmentStoresEntity) {
		this.departmentStoresEntity = departmentStoresEntity;
	}

	public ArrayList<StaffDepartmentAssignmentsEntity> getStaffDepartmentAssignmentsList() {
		return staffDepartmentAssignmentsList;
	}

	public void setStaffDepartmentAssignmentsList(ArrayList<StaffDepartmentAssignmentsEntity> staffDepartmentAssignmentsList) {
		this.staffDepartmentAssignmentsList = staffDepartmentAssignmentsList;
	}

	@Override
	public String toString() {
		return "DepartmentsEntity{" +
			(departmentId != 0 ? "departmentId=" + departmentId + "," : "") +
			(deptStoreId != 0 ? "deptStoreId=" + deptStoreId + "," : "") +
			(departmentName != null ? " departmentName=" + departmentName + "," : "") +
			(departmentStoresEntity != null ? " departmentStoresEntity=" + departmentStoresEntity + "," : "") +
			(staffDepartmentAssignmentsList != null ? " staffDepartmentAssignmentsList=" + staffDepartmentAssignmentsList + "," : "") +
			"}";
	}

}