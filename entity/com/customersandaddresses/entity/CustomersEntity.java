package com.customersandaddresses.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String paymentMethod;

	private String customerName;

	private String dateBecameCustomer;

	private String otherCustomerDetails;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

	private ArrayList<CustomerContactChannelsEntity> customerContactChannelsList;

	private ArrayList<CustomerOrdersEntity> customerOrdersList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getDateBecameCustomer() {
		return dateBecameCustomer;
	}

	public void setDateBecameCustomer(String dateBecameCustomer) {
		this.dateBecameCustomer = dateBecameCustomer;
	}

	public String getOtherCustomerDetails() {
		return otherCustomerDetails;
	}

	public void setOtherCustomerDetails(String otherCustomerDetails) {
		this.otherCustomerDetails = otherCustomerDetails;
	}

	public ArrayList<CustomerAddressesEntity> getCustomerAddressesList() {
		return customerAddressesList;
	}

	public void setCustomerAddressesList(ArrayList<CustomerAddressesEntity> customerAddressesList) {
		this.customerAddressesList = customerAddressesList;
	}

	public ArrayList<CustomerContactChannelsEntity> getCustomerContactChannelsList() {
		return customerContactChannelsList;
	}

	public void setCustomerContactChannelsList(ArrayList<CustomerContactChannelsEntity> customerContactChannelsList) {
		this.customerContactChannelsList = customerContactChannelsList;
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
			(paymentMethod != null ? " paymentMethod=" + paymentMethod + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(dateBecameCustomer != null ? " dateBecameCustomer=" + dateBecameCustomer + "," : "") +
			(otherCustomerDetails != null ? " otherCustomerDetails=" + otherCustomerDetails + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			(customerContactChannelsList != null ? " customerContactChannelsList=" + customerContactChannelsList + "," : "") +
			(customerOrdersList != null ? " customerOrdersList=" + customerOrdersList + "," : "") +
			"}";
	}

}