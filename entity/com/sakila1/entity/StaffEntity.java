package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String firstName;

	private String lastName;

	private int addressId;

	private byte[] picture;

	private String email;

	private int storeId;

	private boolean active;

	private String username;

	private String password;

	private String lastUpdate;

	private ArrayList<PaymentEntity> paymentList;

	private ArrayList<RentalEntity> rentalList;

	private AddressEntity addressEntity;

	private ArrayList<StoreEntity> storeList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public byte[] getPicture() {
		return picture;
	}

	public void setPicture(byte[] picture) {
		this.picture = picture;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}

	public boolean getActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public ArrayList<PaymentEntity> getPaymentList() {
		return paymentList;
	}

	public void setPaymentList(ArrayList<PaymentEntity> paymentList) {
		this.paymentList = paymentList;
	}

	public ArrayList<RentalEntity> getRentalList() {
		return rentalList;
	}

	public void setRentalList(ArrayList<RentalEntity> rentalList) {
		this.rentalList = rentalList;
	}

	public AddressEntity getAddressEntity() {
		return addressEntity;
	}

	public void setAddressEntity(AddressEntity addressEntity) {
		this.addressEntity = addressEntity;
	}

	public ArrayList<StoreEntity> getStoreList() {
		return storeList;
	}

	public void setStoreList(ArrayList<StoreEntity> storeList) {
		this.storeList = storeList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? " staffId=" + staffId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(picture != null ? " picture=" + picture + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(storeId != 0 ? " storeId=" + storeId + "," : "") +
			(active != false ? "active=" + active + "," : "") +
			(username != null ? " username=" + username + "," : "") +
			(password != null ? " password=" + password + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(paymentList != null ? " paymentList=" + paymentList + "," : "") +
			(rentalList != null ? " rentalList=" + rentalList + "," : "") +
			(addressEntity != null ? " addressEntity=" + addressEntity + "," : "") +
			(storeList != null ? " storeList=" + storeList + "," : "") +
			"}";
	}

}