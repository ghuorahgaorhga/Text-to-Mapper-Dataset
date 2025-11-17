package com.behaviormonitoring.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class TeachersEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int teacherId;

	private int addressId;

	private String firstName;

	private String middleName;

	private String lastName;

	private String gender;

	private String cellMobileNumber;

	private String emailAddress;

	private String otherDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<AssessmentNotesEntity> assessmentNotesList;

	private ArrayList<DetentionEntity> detentionList;

	public int getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(int teacherId) {
		this.teacherId = teacherId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<AssessmentNotesEntity> getAssessmentNotesList() {
		return assessmentNotesList;
	}

	public void setAssessmentNotesList(ArrayList<AssessmentNotesEntity> assessmentNotesList) {
		this.assessmentNotesList = assessmentNotesList;
	}

	public ArrayList<DetentionEntity> getDetentionList() {
		return detentionList;
	}

	public void setDetentionList(ArrayList<DetentionEntity> detentionList) {
		this.detentionList = detentionList;
	}

	@Override
	public String toString() {
		return "TeachersEntity{" +
			(teacherId != 0 ? "teacherId=" + teacherId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(gender != null ? " gender=" + gender + "," : "") +
			(cellMobileNumber != null ? " cellMobileNumber=" + cellMobileNumber + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(assessmentNotesList != null ? " assessmentNotesList=" + assessmentNotesList + "," : "") +
			(detentionList != null ? " detentionList=" + detentionList + "," : "") +
			"}";
	}

}