package com.insurancefnol.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerName;

	private ArrayList<CustomersPoliciesEntity> customersPoliciesList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public ArrayList<CustomersPoliciesEntity> getCustomersPoliciesList() {
		return customersPoliciesList;
	}

	public void setCustomersPoliciesList(ArrayList<CustomersPoliciesEntity> customersPoliciesList) {
		this.customersPoliciesList = customersPoliciesList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerName != null ? " customerName=" + customerName + "," : "") +
			(customersPoliciesList != null ? " customersPoliciesList=" + customersPoliciesList + "," : "") +
			"}";
	}

}