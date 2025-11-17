package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

public class StudentsAddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int studentAddressId;

	private int addressId;

	private String addressTypeCode;

	private int studentId;

	private String dateFrom;

	private String dateTo;

	private RefAddressTypesEntity refAddressTypesEntity;

	private AddressesEntity addressesEntity;

	private StudentsEntity studentsEntity;

	public int getStudentAddressId() {
		return studentAddressId;
	}

	public void setStudentAddressId(int studentAddressId) {
		this.studentAddressId = studentAddressId;
	}

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getAddressTypeCode() {
		return addressTypeCode;
	}

	public void setAddressTypeCode(String addressTypeCode) {
		this.addressTypeCode = addressTypeCode;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}

	public RefAddressTypesEntity getRefAddressTypesEntity() {
		return refAddressTypesEntity;
	}

	public void setRefAddressTypesEntity(RefAddressTypesEntity refAddressTypesEntity) {
		this.refAddressTypesEntity = refAddressTypesEntity;
	}

	public AddressesEntity getAddressesEntity() {
		return addressesEntity;
	}

	public void setAddressesEntity(AddressesEntity addressesEntity) {
		this.addressesEntity = addressesEntity;
	}

	public StudentsEntity getStudentsEntity() {
		return studentsEntity;
	}

	public void setStudentsEntity(StudentsEntity studentsEntity) {
		this.studentsEntity = studentsEntity;
	}

	@Override
	public String toString() {
		return "StudentsAddressesEntity{" +
			(studentAddressId != 0 ? "studentAddressId=" + studentAddressId + "," : "") +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(addressTypeCode != null ? " addressTypeCode=" + addressTypeCode + "," : "") +
			(studentId != 0 ? "studentId=" + studentId + "," : "") +
			(dateFrom != null ? " dateFrom=" + dateFrom + "," : "") +
			(dateTo != null ? " dateTo=" + dateTo + "," : "") +
			(refAddressTypesEntity != null ? " refAddressTypesEntity=" + refAddressTypesEntity + "," : "") +
			(addressesEntity != null ? " addressesEntity=" + addressesEntity + "," : "") +
			(studentsEntity != null ? " studentsEntity=" + studentsEntity + "," : "") +
			"}";
	}

}