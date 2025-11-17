package com.customersandproductscontacts.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String paymentMethodCode;

	private String customerNumber;

	private String customerName;

	private String customerAddress;

	private String customerPhone;

	private String customerEmail;

	private ArrayList<CustomerAddressHistoryEntity> customerAddressHistoryList;

	private ArrayList<CustomerOrdersEntity> customerOrdersList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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

	public ArrayList<CustomerAddressHistoryEntity> getCustomerAddressHistoryList() {
		return customerAddressHistoryList;
	}

	public void setCustomerAddressHistoryList(ArrayList<CustomerAddressHistoryEntity> customerAddressHistoryList) {
		this.customerAddressHistoryList = customerAddressHistoryList;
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
			(paymentMethodCode != null ? " paymentMethodCode=" + paymentMethodCode + "," : "") +
			(customerNumber != null ? " customerNumber=" + customerNumber + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customerAddress != null ? " customerAddress=" + customerAddress + "," : "") +
			(customerPhone != null ? " customerPhone=" + customerPhone + "," : "") +
			(customerEmail != null ? " customerEmail=" + customerEmail + "," : "") +
			(customerAddressHistoryList != null ? " customerAddressHistoryList=" + customerAddressHistoryList + "," : "") +
			(customerOrdersList != null ? " customerOrdersList=" + customerOrdersList + "," : "") +
			"}";
	}

}