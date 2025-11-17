package com.customersandaddresses.entity;

import java.io.Serializable;

public class CustomerAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int addressId;

	private String dateAddressFrom;

	private String addressType;

	private String dateAddressTo;

	private CustomersEntity customersEntity;

	private AddressesEntity addressesEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getDateAddressFrom() {
		return dateAddressFrom;
	}

	public void setDateAddressFrom(String dateAddressFrom) {
		this.dateAddressFrom = dateAddressFrom;
	}

	public String getAddressType() {
		return addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public String getDateAddressTo() {
		return dateAddressTo;
	}

	public void setDateAddressTo(String dateAddressTo) {
		this.dateAddressTo = dateAddressTo;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	@Override
	public String toString() {
		return "CustomerAddressesEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateAddressFrom != null ? " dateAddressFrom=" + dateAddressFrom + "," : "") +
			(addressType != null ? " addressType=" + addressType + "," : "") +
			(dateAddressTo != null ? " dateAddressTo=" + dateAddressTo + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			"}";
	}

}