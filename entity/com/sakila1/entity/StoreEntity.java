package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StoreEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int storeId;

	private int managerStaffId;

	private int addressId;

	private String lastUpdate;

	private ArrayList<CustomerEntity> customerList;

	private ArrayList<InventoryEntity> inventoryList;

	private AddressEntity addressEntity;

	private StaffEntity staffEntity;

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public int getManagerStaffId() {
		return managerStaffId;
	}

	public void setManagerStaffId(int managerStaffId) {
		this.managerStaffId = managerStaffId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<CustomerEntity> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(ArrayList<CustomerEntity> customerList) {
		this.customerList = customerList;
	}

	public ArrayList<InventoryEntity> getInventoryList() {
		return inventoryList;
	}

	public void setInventoryList(ArrayList<InventoryEntity> inventoryList) {
		this.inventoryList = inventoryList;
	}

	public AddressEntity getAddressEntity() {
		return addressEntity;
	}

	public void setAddressEntity(AddressEntity addressEntity) {
		this.addressEntity = addressEntity;
	}

	public StaffEntity getStaffEntity() {
		return staffEntity;
	}

	public void setStaffEntity(StaffEntity staffEntity) {
		this.staffEntity = staffEntity;
	}

	@Override
	public String toString() {
		return "StoreEntity{" +
			(storeId != 0 ? " storeId=" + storeId + "," : "") +
			(managerStaffId != 0 ? " managerStaffId=" + managerStaffId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(customerList != null ? " customerList=" + customerList + "," : "") +
			(inventoryList != null ? " inventoryList=" + inventoryList + "," : "") +
			(addressEntity != null ? " addressEntity=" + addressEntity + "," : "") +
			(staffEntity != null ? " staffEntity=" + staffEntity + "," : "") +
			"}";
	}

}