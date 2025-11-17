package com.customerscardtransactions.entity;

import java.io.Serializable;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerFirstName;

	private String customerLastName;

	private String customerAddress;

	private String customerPhone;

	private String customerEmail;

	private String otherCustomerDetails;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerFirstName() {
		return customerFirstName;
	}

	public void setCustomerFirstName(String customerFirstName) {
		this.customerFirstName = customerFirstName;
	}

	public String getCustomerLastName() {
		return customerLastName;
	}

	public void setCustomerLastName(String customerLastName) {
		this.customerLastName = customerLastName;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getOtherCustomerDetails() {
		return otherCustomerDetails;
	}

	public void setOtherCustomerDetails(String otherCustomerDetails) {
		this.otherCustomerDetails = otherCustomerDetails;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerFirstName != null ? " customerFirstName=" + customerFirstName + "," : "") +
			(customerLastName != null ? " customerLastName=" + customerLastName + "," : "") +
			(customerAddress != null ? " customerAddress=" + customerAddress + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmail != null ? " customerEmail=" + customerEmail + "," : "") +
			(otherCustomerDetails != null ? " otherCustomerDetails=" + otherCustomerDetails + "," : "") +
			"}";
	}

}