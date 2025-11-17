package com.customerscampaignsecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class PremisesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int premiseId;

	private String premisesType;

	private String premiseDetails;

	private ArrayList<CustomerAddressesEntity> customerAddressesList;

	public int getPremiseId() {
		return premiseId;
	}

	public void setPremiseId(int premiseId) {
		this.premiseId = premiseId;
	}

	public String getPremisesType() {
		return premisesType;
	}

	public void setPremisesType(String premisesType) {
		this.premisesType = premisesType;
	}

	public String getPremiseDetails() {
		return premiseDetails;
	}

	public void setPremiseDetails(String premiseDetails) {
		this.premiseDetails = premiseDetails;
	}

	public ArrayList<CustomerAddressesEntity> getCustomerAddressesList() {
		return customerAddressesList;
	}

	public void setCustomerAddressesList(ArrayList<CustomerAddressesEntity> customerAddressesList) {
		this.customerAddressesList = customerAddressesList;
	}

	@Override
	public String toString() {
		return "PremisesEntity{" +
			(premiseId != 0 ? "premiseId=" + premiseId + "," : "") +
			(premisesType != null ? " premisesType=" + premisesType + "," : "") +
			(premiseDetails != null ? " premiseDetails=" + premiseDetails + "," : "") +
			(customerAddressesList != null ? " customerAddressesList=" + customerAddressesList + "," : "") +
			"}";
	}

}