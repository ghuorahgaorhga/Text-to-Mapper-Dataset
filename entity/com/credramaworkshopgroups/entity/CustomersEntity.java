package com.credramaworkshopgroups.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String customerId;

	private int addressId;

	private String customerName;

	private String customerPhone;

	private String customerEmailAddress;

	private String otherDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<CustomerOrdersEntity> customerOrdersList;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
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

	public ArrayList<CustomerOrdersEntity> getCustomerOrdersList() {
		return customerOrdersList;
	}

	public void setCustomerOrdersList(ArrayList<CustomerOrdersEntity> customerOrdersList) {
		this.customerOrdersList = customerOrdersList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != null ? " customerId=" + customerId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmailAddress != null ? " customerEmailAddress=" + customerEmailAddress + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(customerOrdersList != null ? " customerOrdersList=" + customerOrdersList + "," : "") +
			"}";
	}

}