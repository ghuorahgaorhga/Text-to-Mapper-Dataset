package com.customerdeliveries.entity;

import java.io.Serializable;

public class CustomerAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int addressId;

	private String dateFrom;

	private String addressType;

	private String dateTo;

	private AddressesEntity addressesEntity;

	private CustomersEntity customersEntity;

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

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getAddressType() {
		return addressType;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "CustomerAddressesEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(addressType != null ? " addressType=" + addressType + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}