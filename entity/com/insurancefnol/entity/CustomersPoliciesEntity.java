package com.insurancefnol.entity;

import java.io.Serializable;

public class CustomersPoliciesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int policyId;

	private String dateOpened;

	private String dateClosed;

	private AvailablePoliciesEntity availablePoliciesEntity;

	private CustomersEntity customersEntity;

	private FirstNotificationOfLossEntity firstNotificationOfLossEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getPolicyId() {
		return policyId;
	}

	public void setPolicyId(int policyId) {
		this.policyId = policyId;
	}

	public String getDateOpened() {
		return dateOpened;
	}

	public void setDateOpened(String dateOpened) {
		this.dateOpened = dateOpened;
	}

	public String getDateClosed() {
		return dateClosed;
	}

	public void setDateClosed(String dateClosed) {
		this.dateClosed = dateClosed;
	}

	public AvailablePoliciesEntity getAvailablePoliciesEntity() {
		return availablePoliciesEntity;
	}

	public void setAvailablePoliciesEntity(AvailablePoliciesEntity availablePoliciesEntity) {
		this.availablePoliciesEntity = availablePoliciesEntity;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public FirstNotificationOfLossEntity getFirstNotificationOfLossEntity() {
		return firstNotificationOfLossEntity;
	}

	public void setFirstNotificationOfLossEntity(FirstNotificationOfLossEntity firstNotificationOfLossEntity) {
		this.firstNotificationOfLossEntity = firstNotificationOfLossEntity;
	}

	@Override
	public String toString() {
		return "CustomersPoliciesEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(policyId != 0 ? "policyId=" + policyId + "," : "") +
			(dateOpened != null ? " dateOpened=" + dateOpened + "," : "") +
			(dateClosed != null ? " dateClosed=" + dateClosed + "," : "") +
			(availablePoliciesEntity != null ? " availablePoliciesEntity=" + availablePoliciesEntity + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(firstNotificationOfLossEntity != null ? " firstNotificationOfLossEntity=" + firstNotificationOfLossEntity + "," : "") +
			"}";
	}

}