package com.sakila1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int storeId;

	private String firstName;

	private String lastName;

	private String email;

	private int addressId;

	private boolean active;

	private String createDate;

	private String lastUpdate;

	private StoreEntity storeEntity;

	private AddressEntity addressEntity;

	private ArrayList<PaymentEntity> paymentList;

	private ArrayList<RentalEntity> rentalList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getStoreId() {
		return storeId;
	}

	public void setStoreId(int storeId) {
		this.storeId = storeId;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public boolean getActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdate() {
		return lastUpdate;
	}

	public void setLastUpdate(String lastUpdate) {
		this.lastUpdate = lastUpdate;
	}

	public StoreEntity getStoreEntity() {
		return storeEntity;
	}

	public void setStoreEntity(StoreEntity storeEntity) {
		this.storeEntity = storeEntity;
	}

	public AddressEntity getAddressEntity() {
		return addressEntity;
	}

	public void setAddressEntity(AddressEntity addressEntity) {
		this.addressEntity = addressEntity;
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

	@Override
	public String toString() {
		return "CustomerEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(storeId != 0 ? " storeId=" + storeId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(active != false ? "active=" + active + "," : "") +
			(createDate != null ? " createDate=" + createDate + "," : "") +
			(lastUpdate != null ? " lastUpdate=" + lastUpdate + "," : "") +
			(storeEntity != null ? " storeEntity=" + storeEntity + "," : "") +
			(addressEntity != null ? " addressEntity=" + addressEntity + "," : "") +
			(paymentList != null ? " paymentList=" + paymentList + "," : "") +
			(rentalList != null ? " rentalList=" + rentalList + "," : "") +
			"}";
	}

}