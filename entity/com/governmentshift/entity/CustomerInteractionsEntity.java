package com.governmentshift.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerInteractionsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerInteractionId;

	private int channelId;

	private int customerId;

	private int serviceId;

	private String statusCode;

	private String servicesAndChannelsDetails;

	private CustomersEntity customersEntity;

	private ChannelsEntity channelsEntity;

	private ServicesEntity servicesEntity;

	private ArrayList<IntegrationPlatformEntity> integrationPlatformList;

	public int getCustomerInteractionId() {
		return customerInteractionId;
	}

	public void setCustomerInteractionId(int customerInteractionId) {
		this.customerInteractionId = customerInteractionId;
	}

	public int getChannelId() {
		return channelId;
	}

	public void setChannelId(int channelId) {
		this.channelId = channelId;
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

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getServicesAndChannelsDetails() {
		return servicesAndChannelsDetails;
	}

	public void setServicesAndChannelsDetails(String servicesAndChannelsDetails) {
		this.servicesAndChannelsDetails = servicesAndChannelsDetails;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public ChannelsEntity getChannelsEntity() {
		return channelsEntity;
	}

	public void setChannelsEntity(ChannelsEntity channelsEntity) {
		this.channelsEntity = channelsEntity;
	}

	public ServicesEntity getServicesEntity() {
		return servicesEntity;
	}

	public void setServicesEntity(ServicesEntity servicesEntity) {
		this.servicesEntity = servicesEntity;
	}

	public ArrayList<IntegrationPlatformEntity> getIntegrationPlatformList() {
		return integrationPlatformList;
	}

	public void setIntegrationPlatformList(ArrayList<IntegrationPlatformEntity> integrationPlatformList) {
		this.integrationPlatformList = integrationPlatformList;
	}

	@Override
	public String toString() {
		return "CustomerInteractionsEntity{" +
			(customerInteractionId != 0 ? "customerInteractionId=" + customerInteractionId + "," : "") +
			(channelId != 0 ? "channelId=" + channelId + "," : "") +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(serviceId != 0 ? "serviceId=" + serviceId + "," : "") +
			(statusCode != null ? " statusCode=" + statusCode + "," : "") +
			(servicesAndChannelsDetails != null ? " servicesAndChannelsDetails=" + servicesAndChannelsDetails + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(channelsEntity != null ? " channelsEntity=" + channelsEntity + "," : "") +
			(servicesEntity != null ? " servicesEntity=" + servicesEntity + "," : "") +
			(integrationPlatformList != null ? " integrationPlatformList=" + integrationPlatformList + "," : "") +
			"}";
	}

}