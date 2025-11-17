package com.customercomplaints.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private String gender;

	private String firstName;

	private String lastName;

	private String emailAddress;

	private String phoneNumber;

	private ArrayList<ComplaintsEntity> complaintsList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(phoneNumber != null ? " phoneNumber=" + phoneNumber + "," : "") +
			(complaintsList != null ? " complaintsList=" + complaintsList + "," : "") +
			"}";
	}

}