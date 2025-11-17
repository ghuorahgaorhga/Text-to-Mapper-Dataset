package com.dogkennels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class OwnersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int ownerId;

	private String firstName;

	private String lastName;

	private String street;

	private String city;

	private String state;

	private String zipCode;

	private String emailAddress;

	private String homePhone;

	private String cellNumber;

	private ArrayList<DogsEntity> dogsList;

	public int getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(int ownerId) {
		this.ownerId = ownerId;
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

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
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

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getHomePhone() {
		return homePhone;
	}

	public void setHomePhone(String homePhone) {
		this.homePhone = homePhone;
	}

	public String getCellNumber() {
		return cellNumber;
	}

	public void setCellNumber(String cellNumber) {
		this.cellNumber = cellNumber;
	}

	public ArrayList<DogsEntity> getDogsList() {
		return dogsList;
	}

	public void setDogsList(ArrayList<DogsEntity> dogsList) {
		this.dogsList = dogsList;
	}

	@Override
	public String toString() {
		return "OwnersEntity{" +
			(ownerId != 0 ? "ownerId=" + ownerId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(street != null ? " street=" + street + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(zipCode != null ? " zipCode=" + zipCode + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(homePhone != null ? " homePhone=" + homePhone + "," : "") +
			(cellNumber != null ? " cellNumber=" + cellNumber + "," : "") +
			(dogsList != null ? " dogsList=" + dogsList + "," : "") +
			"}";
	}

}