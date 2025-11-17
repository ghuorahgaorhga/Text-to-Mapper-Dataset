package com.governmentshift.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int serviceId;

	private String serviceDetails;

	private ArrayList<CustomersAndServicesEntity> customersAndServicesList;

	private ArrayList<CustomerInteractionsEntity> customerInteractionsList;

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceDetails() {
		return serviceDetails;
	}

	public void setServiceDetails(String serviceDetails) {
		this.serviceDetails = serviceDetails;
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
		return "ServicesEntity{" +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(serviceDetails != null ? " serviceDetails=" + serviceDetails + "," : "") +
			(customersAndServicesList != null ? " customersAndServicesList=" + customersAndServicesList + "," : "") +
			(customerInteractionsList != null ? " customerInteractionsList=" + customerInteractionsList + "," : "") +
			"}";
	}

}