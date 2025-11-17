package com.drivingschool.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private int customerAddressId;

	private String customerStatusCode;

	private String dateBecameCustomer;

	private String dateOfBirth;

	private String firstName;

	private String lastName;

	private Double amountOutstanding;

	private String emailAddress;

	private String phoneNumber;

	private String cellMobilePhoneNumber;

	private AddressesEntity addressesEntity;

	private ArrayList<CustomerPaymentsEntity> customerPaymentsList;

	private ArrayList<LessonsEntity> lessonsList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getCustomerAddressId() {
		return customerAddressId;
	}

	public void setCustomerAddressId(int customerAddressId) {
		this.customerAddressId = customerAddressId;
	}

	public String getCustomerStatusCode() {
		return customerStatusCode;
	}

	public void setCustomerStatusCode(String customerStatusCode) {
		this.customerStatusCode = customerStatusCode;
	}

	public String getDateBecameCustomer() {
		return dateBecameCustomer;
	}

	public void setDateBecameCustomer(String dateBecameCustomer) {
		this.dateBecameCustomer = dateBecameCustomer;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Double getAmountOutstanding() {
		return amountOutstanding;
	}

	public void setAmountOutstanding(Double amountOutstanding) {
		this.amountOutstanding = amountOutstanding;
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

	public String getCellMobilePhoneNumber() {
		return cellMobilePhoneNumber;
	}

	public void setCellMobilePhoneNumber(String cellMobilePhoneNumber) {
		this.cellMobilePhoneNumber = cellMobilePhoneNumber;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<CustomerPaymentsEntity> getCustomerPaymentsList() {
		return customerPaymentsList;
	}

	public void setCustomerPaymentsList(ArrayList<CustomerPaymentsEntity> customerPaymentsList) {
		this.customerPaymentsList = customerPaymentsList;
	}

	public ArrayList<LessonsEntity> getLessonsList() {
		return lessonsList;
	}

	public void setLessonsList(ArrayList<LessonsEntity> lessonsList) {
		this.lessonsList = lessonsList;
	}

	@Override
	public String toString() {
		return "CustomersEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(customerAddressId != 0 ? "customerAddressId=" + customerAddressId + "," : "") +
			(customerStatusCode != null ? " customerStatusCode=" + customerStatusCode + "," : "") +
			(dateBecameCustomer != null ? " dateBecameCustomer=" + dateBecameCustomer + "," : "") +
			(dateOfBirth != null ? " dateOfBirth=" + dateOfBirth + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(amountOutstanding != null ? " amountOutstanding=" + amountOutstanding + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(phoneNumber != null ? " phoneNumber=" + phoneNumber + "," : "") +
			(cellMobilePhoneNumber != null ? " cellMobilePhoneNumber=" + cellMobilePhoneNumber + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(customerPaymentsList != null ? " customerPaymentsList=" + customerPaymentsList + "," : "") +
			(lessonsList != null ? " lessonsList=" + lessonsList + "," : "") +
			"}";
	}

}