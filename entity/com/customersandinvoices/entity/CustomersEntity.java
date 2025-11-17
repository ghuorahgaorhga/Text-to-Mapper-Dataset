package com.customersandinvoices.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String customerFirstName;

	private String customerMiddleInitial;

	private String customerLastName;

	private String gender;

	private String emailAddress;

	private String loginName;

	private String loginPassword;

	private String phoneNumber;

	private String townCity;

	private String stateCountyProvince;

	private String country;

	private ArrayList<OrdersEntity> ordersList;

	private ArrayList<AccountsEntity> accountsList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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

	public String getTownCity() {
		return townCity;
	}

	public void setTownCity(String townCity) {
		this.townCity = townCity;
	}

	public String getStateCountyProvince() {
		return stateCountyProvince;
	}

	public void setStateCountyProvince(String stateCountyProvince) {
		this.stateCountyProvince = stateCountyProvince;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public ArrayList<OrdersEntity> getOrdersList() {
		return ordersList;
	}

	public void setOrdersList(ArrayList<OrdersEntity> ordersList) {
		this.ordersList = ordersList;
	}

	public ArrayList<AccountsEntity> getAccountsList() {
		return accountsList;
	}

	public void setAccountsList(ArrayList<AccountsEntity> accountsList) {
		this.accountsList = accountsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerFirstName != null ? " customerFirstName=" + customerFirstName + "," : "") +
			(customerMiddleInitial != null ? " customerMiddleInitial=" + customerMiddleInitial + "," : "") +
			(customerLastName != null ? " customerLastName=" + customerLastName + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(loginName != null ? " loginName=" + loginName + "," : "") +
			(loginPassword != null ? " loginPassword=" + loginPassword + "," : "") +
			(phoneNumber != null ? " phoneNumber=" + phoneNumber + "," : "") +
			(townCity != null ? " townCity=" + townCity + "," : "") +
			(stateCountyProvince != null ? " stateCountyProvince=" + stateCountyProvince + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(ordersList != null ? " ordersList=" + ordersList + "," : "") +
			(accountsList != null ? " accountsList=" + accountsList + "," : "") +
			"}";
	}

}