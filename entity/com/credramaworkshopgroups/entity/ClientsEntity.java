package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ClientsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int clientId;

	private int addressId;

	private String customerEmailAddress;

	private String customerName;

	private String customerPhone;

	private String otherDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<BookingsEntity> bookingsList;

	public int getClientId() {
		return clientId;
	}

	public void setClientId(int clientId) {
		this.clientId = clientId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getCustomerEmailAddress() {
		return customerEmailAddress;
	}

	public void setCustomerEmailAddress(String customerEmailAddress) {
		this.customerEmailAddress = customerEmailAddress;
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
		return "ClientsEntity{" +
			(clientId != 0 ? "clientId=" + clientId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(customerEmailAddress != null ? " customerEmailAddress=" + customerEmailAddress + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(bookingsList != null ? " bookingsList=" + bookingsList + "," : "") +
			"}";
	}

}