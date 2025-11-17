package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

public class CustomerAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int premiseId;

	private String dateAddressFrom;

	private String addressTypeCode;

	private String dateAddressTo;

	private CustomersEntity customersEntity;

	private PremisesEntity premisesEntity;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getPremiseId() {
		return premiseId;
	}

	public void setPremiseId(int premiseId) {
		this.premiseId = premiseId;
	}

	public String getDateAddressFrom() {
		return dateAddressFrom;
	}

	public void setDateAddressFrom(String dateAddressFrom) {
		this.dateAddressFrom = dateAddressFrom;
	}

	public String getAddressTypeCode() {
		return addressTypeCode;
	}

	public void setAddressTypeCode(String addressTypeCode) {
		this.addressTypeCode = addressTypeCode;
	}

	public String getDateAddressTo() {
		return dateAddressTo;
	}

	public void setDateAddressTo(String dateAddressTo) {
		this.dateAddressTo = dateAddressTo;
	}

	public CustomersEntity getCustomersEntity() {
		return customersEntity;
	}

	public void setCustomersEntity(CustomersEntity customersEntity) {
		this.customersEntity = customersEntity;
	}

	public PremisesEntity getPremisesEntity() {
		return premisesEntity;
	}

	public void setPremisesEntity(PremisesEntity premisesEntity) {
		this.premisesEntity = premisesEntity;
	}

	@Override
	public String toString() {
		return "CustomerAddressesEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(premiseId != 0 ? "premiseId=" + premiseId + "," : "") +
			(dateAddressFrom != null ? " dateAddressFrom=" + dateAddressFrom + "," : "") +
			(addressTypeCode != null ? " addressTypeCode=" + addressTypeCode + "," : "") +
			(dateAddressTo != null ? " dateAddressTo=" + dateAddressTo + "," : "") +
			(customersEntity != null ? " customersEntity=" + customersEntity + "," : "") +
			(premisesEntity != null ? " premisesEntity=" + premisesEntity + "," : "") +
			"}";
	}

}