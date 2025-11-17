package com.customersandproductscontacts.entity;

import java.io.Serializable;

public class CustomerAddressHistoryEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int addressId;

	private String dateFrom;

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
		return "CustomerAddressHistoryEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}