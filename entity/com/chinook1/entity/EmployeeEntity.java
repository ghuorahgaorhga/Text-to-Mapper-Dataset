package com.chinook1.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class EmployeeEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int employeeId;

	private String lastName;

	private String firstName;

	private String title;

	private int reportsTo;

	private String birthDate;

	private String hireDate;

	private String address;

	private String city;

	private String state;

	private String country;

	private String postalCode;

	private String phone;

	private String fax;

	private String email;

	private ArrayList<CustomerEntity> customerList;

	private EmployeeEntity employeeEntity;

	private ArrayList<EmployeeEntity> employeeList;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getReportsTo() {
		return reportsTo;
	}

	public void setReportsTo(int reportsTo) {
		this.reportsTo = reportsTo;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getHireDate() {
		return hireDate;
	}

	public void setHireDate(String hireDate) {
		this.hireDate = hireDate;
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

	public ArrayList<CustomerEntity> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(ArrayList<CustomerEntity> customerList) {
		this.customerList = customerList;
	}

	public EmployeeEntity getEmployeeEntity() {
		return employeeEntity;
	}

	public void setEmployeeEntity(EmployeeEntity employeeEntity) {
		this.employeeEntity = employeeEntity;
	}

	public ArrayList<EmployeeEntity> getEmployeeList() {
		return employeeList;
	}

	public void setEmployeeList(ArrayList<EmployeeEntity> employeeList) {
		this.employeeList = employeeList;
	}

	@Override
	public String toString() {
		return "EmployeeEntity{" +
			(employeeId != 0 ? "employeeId=" + employeeId + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(title != null ? " title=" + title + "," : "") +
			(reportsTo != 0 ? "reportsTo=" + reportsTo + "," : "") +
			(birthDate != null ? " birthDate=" + birthDate + "," : "") +
			(hireDate != null ? " hireDate=" + hireDate + "," : "") +
			(address != null ? " address=" + address + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(postalCode != null ? " postalCode=" + postalCode + "," : "") +
			(phone != null ? " phone=" + phone + "," : "") +
			(fax != null ? " fax=" + fax + "," : "") +
			(email != null ? " email=" + email + "," : "") +
			(customerList != null ? " customerList=" + customerList + "," : "") +
			(employeeEntity != null ? " employeeEntity=" + employeeEntity + "," : "") +
			(employeeList != null ? " employeeList=" + employeeList + "," : "") +
			"}";
	}

}