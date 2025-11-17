package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class CustomerEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int customerId;

	private String firstName;

	private String lastName;

	private String company;

	private String address;

	private String city;

	private String state;

	private String country;

	private String postalCode;

	private String phone;

	private String fax;

	private String email;

	private int supportRepId;

	private EmployeeEntity employeeEntity;

	private ArrayList<InvoiceEntity> invoiceList;

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getSupportRepId() {
		return supportRepId;
	}

	public void setSupportRepId(int supportRepId) {
		this.supportRepId = supportRepId;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	public ArrayList<InvoiceEntity> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(ArrayList<InvoiceEntity> invoiceList) {
		this.invoiceList = invoiceList;
	}

	@Override
	public String toString() {
		return "CustomerEntity{" +
			(customerId != 0 ? "customerId=" + customerId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(company != null ? " company=" + company + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(postalCode != null ? " postalCode=" + postalCode + "," : "") +
			(phone != null ? " phone=" + phone + "," : "") +
			(fax != null ? " fax=" + fax + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(supportRepId != 0 ? "supportRepId=" + supportRepId + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			(invoiceList != null ? " invoiceList=" + invoiceList + "," : "") +
			"}";
	}

}