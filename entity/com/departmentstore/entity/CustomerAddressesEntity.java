package com.departmentstore.entity;

import java.io.Serializable;

public class CustomerAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int addressId;

	private String dateFrom;

	private String dateTo;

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

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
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
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			"}";
	}

}