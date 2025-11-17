package com.studentassessment.entity;

import java.io.Serializable;

public class PeopleEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int personId;

	private String firstName;

	private String middleName;

	private String lastName;

	private String cellMobileNumber;

	private String emailAddress;

	private String loginName;

	private String password;

	private StudentsEntity studentsEntity;

	private PeopleAddressesEntity peopleAddressesEntity;

	private CandidatesEntity candidatesEntity;

	public int getPersonId() {
		return personId;
	}

	public void setPersonId(int personId) {
		this.personId = personId;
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

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	public PeopleAddressesEntity getPeopleAddressesEntity() {
		return peopleAddressesEntity;
	}

	public void setPeopleAddressesEntity(PeopleAddressesEntity peopleAddressesEntity) {
		this.peopleAddressesEntity = peopleAddressesEntity;
	}

	public CandidatesEntity getCandidatesEntity() {
		return candidatesEntity;
	}

	public void setCandidatesEntity(CandidatesEntity candidatesEntity) {
		this.candidatesEntity = candidatesEntity;
	}

	@Override
	public String toString() {
		return "PeopleEntity{" +
			(personId != 0 ? "personId=" + personId + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(cellMobileNumber != null ? " cellMobileNumber=" + cellMobileNumber + "," : "") +
			(emailAddress != null ? " emailAddress=" + emailAddress + "," : "") +
			(loginName != null ? " loginName=" + loginName + "," : "") +
			(password != null ? " password=" + password + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			(peopleAddressesEntity != null ? " peopleAddressesEntity=" + peopleAddressesEntity + "," : "") +
			(candidatesEntity != null ? " candidatesEntity=" + candidatesEntity + "," : "") +
			"}";
	}

}