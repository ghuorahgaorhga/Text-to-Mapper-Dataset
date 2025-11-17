package com.behaviormonitoring.entity;

import java.io.Serializable;

public class StudentAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentId;

	private int addressId;

	private String dateAddressFrom;

	private String dateAddressTo;

	private Double monthlyRental;

	private String otherDetails;

	private StudentsEntity studentsEntity;

	private AddressesEntity addressesEntity;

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

	public String getDateAddressFrom() {
		return dateAddressFrom;
	}

	public void setDateAddressFrom(String dateAddressFrom) {
		this.dateAddressFrom = dateAddressFrom;
	}

	public String getDateAddressTo() {
		return dateAddressTo;
	}

	public void setDateAddressTo(String dateAddressTo) {
		this.dateAddressTo = dateAddressTo;
	}

	public Double getMonthlyRental() {
		return monthlyRental;
	}

	public void setMonthlyRental(Double monthlyRental) {
		this.monthlyRental = monthlyRental;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	@Override
	public String toString() {
		return "StudentAddressesEntity{" +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(dateAddressFrom != null ? " dateAddressFrom=" + dateAddressFrom + "," : "") +
			(dateAddressTo != null ? " dateAddressTo=" + dateAddressTo + "," : "") +
			(monthlyRental != null ? " monthlyRental=" + monthlyRental + "," : "") +
			(otherDetails != null ? " otherDetails=" + otherDetails + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			"}";
	}

}