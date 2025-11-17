package com.crestudentsinformationsystems.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class RefAddressTypesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private String addressTypeCode;

	private String addressTypeDescription;

	private ArrayList<StudentsAddressesEntity> studentsAddressesList;

	public String getAddressTypeCode() {
		return addressTypeCode;
	}

	public void setAddressTypeCode(String addressTypeCode) {
		this.addressTypeCode = addressTypeCode;
	}

	public String getAddressTypeDescription() {
		return addressTypeDescription;
	}

	public void setAddressTypeDescription(String addressTypeDescription) {
		this.addressTypeDescription = addressTypeDescription;
	}

	public ArrayList<StudentsAddressesEntity> getStudentsAddressesList() {
		return studentsAddressesList;
	}

	public void setStudentsAddressesList(ArrayList<StudentsAddressesEntity> studentsAddressesList) {
		this.studentsAddressesList = studentsAddressesList;
	}

	@Override
	public String toString() {
		return "RefAddressTypesEntity{" +
			(addressTypeCode != null ? " addressTypeCode=" + addressTypeCode + "," : "") +
			(addressTypeDescription != null ? " addressTypeDescription=" + addressTypeDescription + "," : "") +
			(studentsAddressesList != null ? " studentsAddressesList=" + studentsAddressesList + "," : "") +
			"}";
	}

}