package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PerformersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int performerId;

	private int addressId;

	private String customerName;

	private String customerPhone;

	private String customerEmailAddress;

	private String otherDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<BookingsEntity> bookingsList;

	public int getPerformerId() {
		return performerId;
	}

	public void setPerformerId(int performerId) {
		this.performerId = performerId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getCustomerEmailAddress() {
		return customerEmailAddress;
	}

	public void setCustomerEmailAddress(String customerEmailAddress) {
		this.customerEmailAddress = customerEmailAddress;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<BookingsEntity> getBookingsList() {
		return bookingsList;
	}

	public void setBookingsList(ArrayList<BookingsEntity> bookingsList) {
		this.bookingsList = bookingsList;
	}

	@Override
	public String toString() {
		return "PerformersEntity{" +
			(performerId != 0 ? "performerId=" + performerId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmailAddress != null ? " customerEmailAddress=" + customerEmailAddress + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(bookingsList != null ? " bookingsList=" + bookingsList + "," : "") +
			"}";
	}

}