package com.behaviormonitoring.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StudentsEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int addressId;

	private String firstName;

	private String middleName;

	private String lastName;

	private String cellMobileNumber;

	private String emailAddress;

	private String dateFirstRental;

	private String dateLeftUniversity;

	private String otherStudentDetails;

	private AddressesEntity addressesEntity;

	private ArrayList<AssessmentNotesEntity> assessmentNotesList;

	private ArrayList<BehaviorIncidentEntity> behaviorIncidentList;

	private ArrayList<StudentAddressesEntity> studentAddressesList;

	private ArrayList<DetentionEntity> detentionList;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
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

	public String getDateFirstRental() {
		return dateFirstRental;
	}

	public void setDateFirstRental(String dateFirstRental) {
		this.dateFirstRental = dateFirstRental;
	}

	public String getDateLeftUniversity() {
		return dateLeftUniversity;
	}

	public void setDateLeftUniversity(String dateLeftUniversity) {
		this.dateLeftUniversity = dateLeftUniversity;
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

	public ArrayList<AssessmentNotesEntity> getAssessmentNotesList() {
		return assessmentNotesList;
	}

	public void setAssessmentNotesList(ArrayList<AssessmentNotesEntity> assessmentNotesList) {
		this.assessmentNotesList = assessmentNotesList;
	}

	public ArrayList<BehaviorIncidentEntity> getBehaviorIncidentList() {
		return behaviorIncidentList;
	}

	public void setBehaviorIncidentList(ArrayList<BehaviorIncidentEntity> behaviorIncidentList) {
		this.behaviorIncidentList = behaviorIncidentList;
	}

	public ArrayList<StudentAddressesEntity> getStudentAddressesList() {
		return studentAddressesList;
	}

	public void setStudentAddressesList(ArrayList<StudentAddressesEntity> studentAddressesList) {
		this.studentAddressesList = studentAddressesList;
	}

	public ArrayList<DetentionEntity> getDetentionList() {
		return detentionList;
	}

	public void setDetentionList(ArrayList<DetentionEntity> detentionList) {
		this.detentionList = detentionList;
	}

	@Override
	public String toString() {
		return "StudentsEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(cellMobileNumber != null ? " cellMobileNumber=" + cellMobileNumber + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(dateFirstRental != null ? " dateFirstRental=" + dateFirstRental + "," : "") +
			(dateLeftUniversity != null ? " dateLeftUniversity=" + dateLeftUniversity + "," : "") +
			(otherStudentDetails != null ? " otherStudentDetails=" + otherStudentDetails + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(assessmentNotesList != null ? " assessmentNotesList=" + assessmentNotesList + "," : "") +
			(behaviorIncidentList != null ? " behaviorIncidentList=" + behaviorIncidentList + "," : "") +
			(studentAddressesList != null ? " studentAddressesList=" + studentAddressesList + "," : "") +
			(detentionList != null ? " detentionList=" + detentionList + "," : "") +
			"}";
	}

}