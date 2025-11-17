package com.dogkennels.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class ProfessionalsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int professionalId;

	private String roleCode;

	private String firstName;

	private String street;

	private String city;

	private String state;

	private String zipCode;

	private String lastName;

	private String emailAddress;

	private String homePhone;

	private String cellNumber;

	private ArrayList<TreatmentsEntity> treatmentsList;

	public int getProfessionalId() {
		return professionalId;
	}

	public void setProfessionalId(int professionalId) {
		this.professionalId = professionalId;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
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

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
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

	public ArrayList<TreatmentsEntity> getTreatmentsList() {
		return treatmentsList;
	}

	public void setTreatmentsList(ArrayList<TreatmentsEntity> treatmentsList) {
		this.treatmentsList = treatmentsList;
	}

	@Override
	public String toString() {
		return "ProfessionalsEntity{" +
			(professionalId != 0 ? "professionalId=" + professionalId + "," : "") +
			(roleCode != null ? " roleCode=" + roleCode + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(street != null ? " street=" + street + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(state != null ? " state=" + state + "," : "") +
			(zipCode != null ? " zipCode=" + zipCode + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(homePhone != null ? " homePhone=" + homePhone + "," : "") +
			(cellNumber != null ? " cellNumber=" + cellNumber + "," : "") +
			(treatmentsList != null ? " treatmentsList=" + treatmentsList + "," : "") +
			"}";
	}

}