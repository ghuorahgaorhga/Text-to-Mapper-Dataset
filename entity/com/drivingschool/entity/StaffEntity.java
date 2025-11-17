package com.drivingschool.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class StaffEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int staffId;

	private int staffAddressId;

	private String nickname;

	private String firstName;

	private String middleName;

	private String lastName;

	private String dateOfBirth;

	private String dateJoinedStaff;

	private String dateLeftStaff;

	private AddressesEntity addressesEntity;

	private ArrayList<LessonsEntity> lessonsList;

	public int getStaffId() {
		return staffId;
	}

	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}

	public int getStaffAddressId() {
		return staffAddressId;
	}

	public void setStaffAddressId(int staffAddressId) {
		this.staffAddressId = staffAddressId;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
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

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getDateJoinedStaff() {
		return dateJoinedStaff;
	}

	public void setDateJoinedStaff(String dateJoinedStaff) {
		this.dateJoinedStaff = dateJoinedStaff;
	}

	public String getDateLeftStaff() {
		return dateLeftStaff;
	}

	public void setDateLeftStaff(String dateLeftStaff) {
		this.dateLeftStaff = dateLeftStaff;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public ArrayList<LessonsEntity> getLessonsList() {
		return lessonsList;
	}

	public void setLessonsList(ArrayList<LessonsEntity> lessonsList) {
		this.lessonsList = lessonsList;
	}

	@Override
	public String toString() {
		return "StaffEntity{" +
			(staffId != 0 ? "staffId=" + staffId + "," : "") +
			(staffAddressId != 0 ? "staffAddressId=" + staffAddressId + "," : "") +
			(nickname != null ? " nickname=" + nickname + "," : "") +
			(firstName != null ? " firstName=" + firstName + "," : "") +
			(middleName != null ? " middleName=" + middleName + "," : "") +
			(lastName != null ? " lastName=" + lastName + "," : "") +
			(dateOfBirth != null ? " dateOfBirth=" + dateOfBirth + "," : "") +
			(dateJoinedStaff != null ? " dateJoinedStaff=" + dateJoinedStaff + "," : "") +
			(dateLeftStaff != null ? " dateLeftStaff=" + dateLeftStaff + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(lessonsList != null ? " lessonsList=" + lessonsList + "," : "") +
			"}";
	}

}