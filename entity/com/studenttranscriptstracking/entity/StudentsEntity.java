package com.studenttranscriptstracking.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int currentAddressId;

	private int permanentAddressId;

	private String firstName;

	private String middleName;

	private String lastName;

	private String cellMobileNumber;

	private String emailAddress;

	private String ssn;

	private String dateFirstRegistered;

	private String dateLeft;

	private String otherStudentDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<StudentEnrolmentEntity> studentEnrolmentList;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public int getCurrentAddressId() {
		return currentAddressId;
	}

	public void setCurrentAddressId(int currentAddressId) {
		this.currentAddressId = currentAddressId;
	}

	public int getPermanentAddressId() {
		return permanentAddressId;
	}

	public void setPermanentAddressId(int permanentAddressId) {
		this.permanentAddressId = permanentAddressId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCellMobileNumber() {
		return cellMobileNumber;
	}

	public void setCellMobileNumber(String cellMobileNumber) {
		this.cellMobileNumber = cellMobileNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
	}

	public String getDateFirstRegistered() {
		return dateFirstRegistered;
	}

	public void setDateFirstRegistered(String dateFirstRegistered) {
		this.dateFirstRegistered = dateFirstRegistered;
	}

	public String getDateLeft() {
		return dateLeft;
	}

	public void setDateLeft(String dateLeft) {
		this.dateLeft = dateLeft;
	}

	public String getOtherStudentDetails() {
		return otherStudentDetails;
	}

	public void setOtherStudentDetails(String otherStudentDetails) {
		this.otherStudentDetails = otherStudentDetails;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<StudentEnrolmentEntity> getStudentEnrolmentList() {
		return studentEnrolmentList;
	}

	public void setStudentEnrolmentList(ArrayList<StudentEnrolmentEntity> studentEnrolmentList) {
		this.studentEnrolmentList = studentEnrolmentList;
	}

	@Override
	public String toString() {
		return "StudentsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(currentAddressId != 0 ? "currentAddressId=" + currentAddressId + "," : "") +
			(permanentAddressId != 0 ? "permanentAddressId=" + permanentAddressId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(cellMobileNumber != null ? " cellMobileNumber=" + cellMobileNumber + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(ssn != null ? " ssn=" + ssn + "," : "") +
			(dateFirstRegistered != null ? " dateFirstRegistered=" + dateFirstRegistered + "," : "") +
			(dateLeft != null ? " dateLeft=" + dateLeft + "," : "") +
			(otherStudentDetails != null ? " otherStudentDetails=" + otherStudentDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(studentEnrolmentList != null ? " studentEnrolmentList=" + studentEnrolmentList + "," : "") +
			"}";
	}

}