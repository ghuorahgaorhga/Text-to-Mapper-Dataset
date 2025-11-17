package com.localgovtandlot.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerDetails;

	private ArrayList<CustomerEventsEntity> customerEventsList;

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

	public ArrayList<CustomerEventsEntity> getCustomerEventsList() {
		return customerEventsList;
	}

	public void setCustomerEventsList(ArrayList<CustomerEventsEntity> customerEventsList) {
		this.customerEventsList = customerEventsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerDetails != null ? " customerDetails=" + customerDetails + "," : "") +
			(customerEventsList != null ? " customerEventsList=" + customerEventsList + "," : "") +
			"}";
	}

}