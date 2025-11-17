package com.ecommerce.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String genderCode;

	private String customerFirstName;

	private String customerMiddleInitial;

	private String customerLastName;

	private String emailAddress;

	private String loginName;

	private String loginPassword;

	private String phoneNumber;

	private String addressLine1;

	private String townCity;

	private String county;

	private String country;

	private ArrayList<CustomerPaymentMethodsEntity> customerPaymentMethodsList;

	private ArrayList<OrdersEntity> ordersList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getGenderCode() {
		return genderCode;
	}

	public void setGenderCode(String genderCode) {
		this.genderCode = genderCode;
	}

	public String getCustomerFirstName() {
		return customerFirstName;
	}

	public void setCustomerFirstName(String customerFirstName) {
		this.customerFirstName = customerFirstName;
	}

	public String getCustomerMiddleInitial() {
		return customerMiddleInitial;
	}

	public void setCustomerMiddleInitial(String customerMiddleInitial) {
		this.customerMiddleInitial = customerMiddleInitial;
	}

	public String getCustomerLastName() {
		return customerLastName;
	}

	public void setCustomerLastName(String customerLastName) {
		this.customerLastName = customerLastName;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getLoginPassword() {
		return loginPassword;
	}

	public void setLoginPassword(String loginPassword) {
		this.loginPassword = loginPassword;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getTownCity() {
		return townCity;
	}

	public void setTownCity(String townCity) {
		this.townCity = townCity;
	}

	public String getCounty() {
		return county;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public ArrayList<CustomerPaymentMethodsEntity> getCustomerPaymentMethodsList() {
		return customerPaymentMethodsList;
	}

	public void setCustomerPaymentMethodsList(ArrayList<CustomerPaymentMethodsEntity> customerPaymentMethodsList) {
		this.customerPaymentMethodsList = customerPaymentMethodsList;
	}

	public ArrayList<OrdersEntity> getOrdersList() {
		return ordersList;
	}

	public void setOrdersList(ArrayList<OrdersEntity> ordersList) {
		this.ordersList = ordersList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(genderCode != null ? " genderCode=" + genderCode + "," : "") +
			(customerFirstName != null ? " customerFirstName=" + customerFirstName + "," : "") +
			(customerMiddleInitial != null ? " customerMiddleInitial=" + customerMiddleInitial + "," : "") +
			(customerLastName != null ? " customerLastName=" + customerLastName + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(loginName != null ? " loginName=" + loginName + "," : "") +
			(loginPassword != null ? " loginPassword=" + loginPassword + "," : "") +
			(phoneNumber != null ? " phoneNumber=" + phoneNumber + "," : "") +
			(addressLine1 != null ? " addressLine1=" + addressLine1 + "," : "") +
			(townCity != null ? " townCity=" + townCity + "," : "") +
			(county != null ? " county=" + county + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(customerPaymentMethodsList != null ? " customerPaymentMethodsList=" + customerPaymentMethodsList + "," : "") +
			(ordersList != null ? " ordersList=" + ordersList + "," : "") +
			"}";
	}

}