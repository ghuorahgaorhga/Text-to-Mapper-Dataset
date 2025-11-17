package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentStoreChainEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int deptStoreChainId;

	private String deptStoreChainName;

	private ArrayList<DepartmentStoresEntity> departmentStoresList;

	public int getDeptStoreChainId() {
		return deptStoreChainId;
	}

	public void setDeptStoreChainId(int deptStoreChainId) {
		this.deptStoreChainId = deptStoreChainId;
	}

	public String getDeptStoreChainName() {
		return deptStoreChainName;
	}

	public void setDeptStoreChainName(String deptStoreChainName) {
		this.deptStoreChainName = deptStoreChainName;
	}

	public ArrayList<DepartmentStoresEntity> getDepartmentStoresList() {
		return departmentStoresList;
	}

	public void setDepartmentStoresList(ArrayList<DepartmentStoresEntity> departmentStoresList) {
		this.departmentStoresList = departmentStoresList;
	}

	@Override
	public String toString() {
		return "DepartmentStoreChainEntity{" +
			(deptStoreChainId != 0 ? "deptStoreChainId=" + deptStoreChainId + "," : "") +
			(deptStoreChainName != null ? " deptStoreChainName=" + deptStoreChainName + "," : "") +
			(departmentStoresList != null ? " departmentStoresList=" + departmentStoresList + "," : "") +
			"}";
	}

}