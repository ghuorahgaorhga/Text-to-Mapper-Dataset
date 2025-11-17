package com.customercomplaints.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerTypeCode;

	private String addressLine1;

	private String addressLine2;

	private String townCity;

	private String state;

	private String emailAddress;

	private String phoneNumber;

	private ArrayList<ComplaintsEntity> complaintsList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerTypeCode() {
		return customerTypeCode;
	}

	public void setCustomerTypeCode(String customerTypeCode) {
		this.customerTypeCode = customerTypeCode;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getTownCity() {
		return townCity;
	}

	public void setTownCity(String townCity) {
		this.townCity = townCity;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public ArrayList<ComplaintsEntity> getComplaintsList() {
		return complaintsList;
	}

	public void setComplaintsList(ArrayList<ComplaintsEntity> complaintsList) {
		this.complaintsList = complaintsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerTypeCode != null ? " customerTypeCode=" + customerTypeCode + "," : "") +
			(addressLine1 != null ? " addressLine1=" + addressLine1 + "," : "") +
			(addressLine2 != null ? " addressLine2=" + addressLine2 + "," : "") +
			(townCity != null ? " townCity=" + townCity + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(phoneNumber != null ? " phoneNumber=" + phoneNumber + "," : "") +
			(complaintsList != null ? " complaintsList=" + complaintsList + "," : "") +
			"}";
	}

}