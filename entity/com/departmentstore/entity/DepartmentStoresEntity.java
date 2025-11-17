package com.departmentstore.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class DepartmentStoresEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int deptStoreId;

	private int deptStoreChainId;

	private String storeName;

	private String storeAddress;

	private String storePhone;

	private String storeEmail;

	private DepartmentStoreChainEntity departmentStoreChainEntity;

	private ArrayList<DepartmentsEntity> departmentsList;

	public int getDeptStoreId() {
		return deptStoreId;
	}

	public void setDeptStoreId(int deptStoreId) {
		this.deptStoreId = deptStoreId;
	}

	public int getDeptStoreChainId() {
		return deptStoreChainId;
	}

	public void setDeptStoreChainId(int deptStoreChainId) {
		this.deptStoreChainId = deptStoreChainId;
	}

	public String getStoreName() {
		return storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public String getStoreAddress() {
		return storeAddress;
	}

	public void setStoreAddress(String storeAddress) {
		this.storeAddress = storeAddress;
	}

	public String getStorePhone() {
		return storePhone;
	}

	public void setStorePhone(String storePhone) {
		this.storePhone = storePhone;
	}

	public String getStoreEmail() {
		return storeEmail;
	}

	public void setStoreEmail(String storeEmail) {
		this.storeEmail = storeEmail;
	}

	public DepartmentStoreChainEntity getDepartmentStoreChainEntity() {
		return departmentStoreChainEntity;
	}

	public void setDepartmentStoreChainEntity(DepartmentStoreChainEntity departmentStoreChainEntity) {
		this.departmentStoreChainEntity = departmentStoreChainEntity;
	}

	public ArrayList<DepartmentsEntity> getDepartmentsList() {
		return departmentsList;
	}

	public void setDepartmentsList(ArrayList<DepartmentsEntity> departmentsList) {
		this.departmentsList = departmentsList;
	}

	@Override
	public String toString() {
		return "DepartmentStoresEntity{" +
			(deptStoreId != 0 ? "deptStoreId=" + deptStoreId + "," : "") +
			(deptStoreChainId != 0 ? "deptStoreChainId=" + deptStoreChainId + "," : "") +
			(storeName != null ? " storeName=" + storeName + "," : "") +
			(storeAddress != null ? " storeAddress=" + storeAddress + "," : "") +
			(storePhone != null ? " storePhone=" + storePhone + "," : "") +
			(storeEmail != null ? " storeEmail=" + storeEmail + "," : "") +
			(departmentStoreChainEntity != null ? " departmentStoreChainEntity=" + departmentStoreChainEntity + "," : "") +
			(departmentsList != null ? " departmentsList=" + departmentsList + "," : "") +
			"}";
	}

}