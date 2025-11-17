package com.governmentshift.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerDetails;

	private ArrayList<CustomersAndServicesEntity> customersAndServicesList;

	private ArrayList<CustomerInteractionsEntity> customerInteractionsList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerDetails() {
		return customerDetails;
	}

	public void setCustomerDetails(String customerDetails) {
		this.customerDetails = customerDetails;
	}

	public ArrayList<CustomersAndServicesEntity> getCustomersAndServicesList() {
		return customersAndServicesList;
	}

	public void setCustomersAndServicesList(ArrayList<CustomersAndServicesEntity> customersAndServicesList) {
		this.customersAndServicesList = customersAndServicesList;
	}

	public ArrayList<CustomerInteractionsEntity> getCustomerInteractionsList() {
		return customerInteractionsList;
	}

	public void setCustomerInteractionsList(ArrayList<CustomerInteractionsEntity> customerInteractionsList) {
		this.customerInteractionsList = customerInteractionsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerDetails != null ? " customerDetails=" + customerDetails + "," : "") +
			(customersAndServicesList != null ? " customersAndServicesList=" + customersAndServicesList + "," : "") +
			(customerInteractionsList != null ? " customerInteractionsList=" + customerInteractionsList + "," : "") +
			"}";
	}

}