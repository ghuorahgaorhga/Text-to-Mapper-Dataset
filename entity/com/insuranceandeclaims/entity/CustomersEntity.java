package com.insuranceandeclaims.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerDetails;

	private ArrayList<PoliciesEntity> policiesList;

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

	public ArrayList<PoliciesEntity> getPoliciesList() {
		return policiesList;
	}

	public void setPoliciesList(ArrayList<PoliciesEntity> policiesList) {
		this.policiesList = policiesList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerDetails != null ? " customerDetails=" + customerDetails + "," : "") +
			(policiesList != null ? " policiesList=" + policiesList + "," : "") +
			"}";
	}

}