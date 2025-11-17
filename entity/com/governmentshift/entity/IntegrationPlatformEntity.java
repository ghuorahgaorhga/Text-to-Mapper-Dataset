package com.governmentshift.entity;

import java.io.Serializable;

public class IntegrationPlatformEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int integrationPlatformId;

	private int customerInteractionId;

	private String integrationPlatformDetails;

	private CustomerInteractionsEntity customerInteractionsEntity;

	public int getIntegrationPlatformId() {
		return integrationPlatformId;
	}

	public void setIntegrationPlatformId(int integrationPlatformId) {
		this.integrationPlatformId = integrationPlatformId;
	}

	public int getCustomerInteractionId() {
		return customerInteractionId;
	}

	public void setCustomerInteractionId(int customerInteractionId) {
		this.customerInteractionId = customerInteractionId;
	}

	public String getIntegrationPlatformDetails() {
		return integrationPlatformDetails;
	}

	public void setIntegrationPlatformDetails(String integrationPlatformDetails) {
		this.integrationPlatformDetails = integrationPlatformDetails;
	}

	public CustomerInteractionsEntity getCustomerInteractionsEntity() {
		return customerInteractionsEntity;
	}

	public void setCustomerInteractionsEntity(CustomerInteractionsEntity customerInteractionsEntity) {
		this.customerInteractionsEntity = customerInteractionsEntity;
	}

	@Override
	public String toString() {
		return "IntegrationPlatformEntity{" +
			(integrationPlatformId != 0 ? "integrationPlatformId=" + integrationPlatformId + "," : "") +
			(customerInteractionId != 0 ? "customerInteractionId=" + customerInteractionId + "," : "") +
			(integrationPlatformDetails != null ? " integrationPlatformDetails=" + integrationPlatformDetails + "," : "") +
			(customerInteractionsEntity != null ? " customerInteractionsEntity=" + customerInteractionsEntity + "," : "") +
			"}";
	}

}