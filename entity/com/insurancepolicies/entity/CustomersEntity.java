package com.insurancepolicies.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerDetails;

	private ArrayList<CustomerPoliciesEntity> customerPoliciesList;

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

	public ArrayList<CustomerPoliciesEntity> getCustomerPoliciesList() {
		return customerPoliciesList;
	}

	public void setCustomerPoliciesList(ArrayList<CustomerPoliciesEntity> customerPoliciesList) {
		this.customerPoliciesList = customerPoliciesList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerDetails != null ? " customerDetails=" + customerDetails + "," : "") +
			(customerPoliciesList != null ? " customerPoliciesList=" + customerPoliciesList + "," : "") +
			"}";
	}

}