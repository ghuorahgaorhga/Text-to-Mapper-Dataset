package com.customersandorders.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int addressId;

	private String paymentMethodCode;

	private String customerNumber;

	private String customerName;

	private String customerAddress;

	private String customerPhone;

	private String customerEmail;

	private ArrayList<CustomerOrdersEntity> customerOrdersList;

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

	public String getPaymentMethodCode() {
		return paymentMethodCode;
	}

	public void setPaymentMethodCode(String paymentMethodCode) {
		this.paymentMethodCode = paymentMethodCode;
	}

	public String getCustomerNumber() {
		return customerNumber;
	}

	public void setCustomerNumber(String customerNumber) {
		this.customerNumber = customerNumber;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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

	public ArrayList<CustomerOrdersEntity> getCustomerOrdersList() {
		return customerOrdersList;
	}

	public void setCustomerOrdersList(ArrayList<CustomerOrdersEntity> customerOrdersList) {
		this.customerOrdersList = customerOrdersList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(customerNumber != null ? " customerNumber=" + customerNumber + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerAddress != null ? " customerAddress=" + customerAddress + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmail != null ? " customerEmail=" + customerEmail + "," : "") +
			(customerOrdersList != null ? " customerOrdersList=" + customerOrdersList + "," : "") +
			"}";
	}

}