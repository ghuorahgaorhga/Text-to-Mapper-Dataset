package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String address;

	private String address2;

	private String district;

	private int cityId;

	private String postalCode;

	private String phone;

	private String lastUpdate;

	private CityEntity cityEntity;

	private CustomerEntity customerEntity;

	private ArrayList<StaffEntity> staffList;

	private ArrayList<StoreEntity> storeList;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public int getCityId() {
		return cityId;
	}

	public void setCityId(int cityId) {
		this.cityId = cityId;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public CityEntity getCityEntity() {
		return cityEntity;
	}

	public void setCityEntity(CityEntity cityEntity) {
		this.cityEntity = cityEntity;
	}

	public CustomerEntity getCustomerEntity() {
		return customerEntity;
	}

	public void setCustomerEntity(CustomerEntity customerEntity) {
		this.customerEntity = customerEntity;
	}

	public ArrayList<StaffEntity> getStaffList() {
		return staffList;
	}

	public void setStaffList(ArrayList<StaffEntity> staffList) {
		this.staffList = staffList;
	}

	public ArrayList<StoreEntity> getStoreList() {
		return storeList;
	}

	public void setStoreList(ArrayList<StoreEntity> storeList) {
		this.storeList = storeList;
	}

	@Override
	public String toString() {
		return "AddressEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(address2 != null ? " address2=" + address2 + "," : "") +
			(district != null ? " district=" + district + "," : "") +
			(cityId != 0 ? "cityId=" + cityId + "," : "") +
			(postalCode != null ? " postalCode=" + postalCode + "," : "") +
			(phone != null ? " phone=" + phone + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(cityEntity != null ? " cityEntity=" + cityEntity + "," : "") +
			(customerEntity != null ? " customerEntity=" + customerEntity + "," : "") +
			(staffList != null ? " staffList=" + staffList + "," : "") +
			(storeList != null ? " storeList=" + storeList + "," : "") +
			"}";
	}

}