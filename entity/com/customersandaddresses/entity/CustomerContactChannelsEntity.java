package com.customersandaddresses.entity;

import java.io.Serializable;

public class CustomerContactChannelsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String channelCode;

	private String activeFromDate;

	private String activeToDate;

	private String contactNumber;

	private CustomersEntity customersEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getChannelCode() {
		return channelCode;
	}

	public void setChannelCode(String channelCode) {
		this.channelCode = channelCode;
	}

	public String getActiveFromDate() {
		return activeFromDate;
	}

	public void setActiveFromDate(String activeFromDate) {
		this.activeFromDate = activeFromDate;
	}

	public String getActiveToDate() {
		return activeToDate;
	}

	public void setActiveToDate(String activeToDate) {
		this.activeToDate = activeToDate;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	@Override
	public String toString() {
		return "CustomerContactChannelsEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(channelCode != null ? " channelCode=" + channelCode + "," : "") +
			(activeFromDate != null ? " activeFromDate=" + activeFromDate + "," : "") +
			(activeToDate != null ? " activeToDate=" + activeToDate + "," : "") +
			(contactNumber != null ? " contactNumber=" + contactNumber + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			"}";
	}

}