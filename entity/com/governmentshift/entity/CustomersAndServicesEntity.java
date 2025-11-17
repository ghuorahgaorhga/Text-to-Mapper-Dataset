package com.governmentshift.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersAndServicesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customersAndServicesId;

	private int customerId;

	private int serviceId;

	private String customersAndServicesDetails;

	private CustomersEntity customersEntity;

	private ServicesEntity servicesEntity;

	private ArrayList<AnalyticalLayerEntity> analyticalLayerList;

	public int getCustomersAndServicesId() {
		return customersAndServicesId;
	}

	public void setCustomersAndServicesId(int customersAndServicesId) {
		this.customersAndServicesId = customersAndServicesId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getServiceId() {
		return serviceId;
	}

	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}

	public String getCustomersAndServicesDetails() {
		return customersAndServicesDetails;
	}

	public void setCustomersAndServicesDetails(String customersAndServicesDetails) {
		this.customersAndServicesDetails = customersAndServicesDetails;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	public ArrayList<AnalyticalLayerEntity> getAnalyticalLayerList() {
		return analyticalLayerList;
	}

	public void setAnalyticalLayerList(ArrayList<AnalyticalLayerEntity> analyticalLayerList) {
		this.analyticalLayerList = analyticalLayerList;
	}

	@Override
	public String toString() {
		return "CustomersAndServicesEntity{" +
			(customersAndServicesId != 0 ? "customersAndServicesId=" + customersAndServicesId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(customersAndServicesDetails != null ? " customersAndServicesDetails=" + customersAndServicesDetails + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			(analyticalLayerList != null ? " analyticalLayerList=" + analyticalLayerList + "," : "") +
			"}";
	}

}