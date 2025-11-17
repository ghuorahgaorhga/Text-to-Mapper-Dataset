package com.behaviormonitoring.entity;

import java.io.Serializable;

import java.util.ArrayList;

public class AddressesEntity implements Serializable{

	private static final long serialVersionUID = 1L;

	private int addressId;

	private String line1;

	private String line2;

	private String line3;

	private String city;

	private String zipPostcode;

	private String stateProvinceCounty;

	private String country;

	private String otherAddressDetails;

	private ArrayList<StudentsEntity> studentsList;

	private ArrayList<TeachersEntity> teachersList;

	private ArrayList<StudentAddressesEntity> studentAddressesList;

	public int getAddressId() {
		return addressId;
	}

	public void setAddressId(int addressId) {
		this.addressId = addressId;
	}

	public String getLine1() {
		return line1;
	}

	public void setLine1(String line1) {
		this.line1 = line1;
	}

	public String getLine2() {
		return line2;
	}

	public void setLine2(String line2) {
		this.line2 = line2;
	}

	public String getLine3() {
		return line3;
	}

	public void setLine3(String line3) {
		this.line3 = line3;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getZipPostcode() {
		return zipPostcode;
	}

	public void setZipPostcode(String zipPostcode) {
		this.zipPostcode = zipPostcode;
	}

	public String getStateProvinceCounty() {
		return stateProvinceCounty;
	}

	public void setStateProvinceCounty(String stateProvinceCounty) {
		this.stateProvinceCounty = stateProvinceCounty;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getOtherAddressDetails() {
		return otherAddressDetails;
	}

	public void setOtherAddressDetails(String otherAddressDetails) {
		this.otherAddressDetails = otherAddressDetails;
	}

	public ArrayList<StudentsEntity> getStudentsList() {
		return studentsList;
	}

	public void setStudentsList(ArrayList<StudentsEntity> studentsList) {
		this.studentsList = studentsList;
	}

	public ArrayList<TeachersEntity> getTeachersList() {
		return teachersList;
	}

	public void setTeachersList(ArrayList<TeachersEntity> teachersList) {
		this.teachersList = teachersList;
	}

	public ArrayList<StudentAddressesEntity> getStudentAddressesList() {
		return studentAddressesList;
	}

	public void setStudentAddressesList(ArrayList<StudentAddressesEntity> studentAddressesList) {
		this.studentAddressesList = studentAddressesList;
	}

	@Override
	public String toString() {
		return "AddressesEntity{" +
			(addressId != 0 ? "addressId=" + addressId + "," : "") +
			(line1 != null ? " line1=" + line1 + "," : "") +
			(line2 != null ? " line2=" + line2 + "," : "") +
			(line3 != null ? " line3=" + line3 + "," : "") +
			(city != null ? " city=" + city + "," : "") +
			(zipPostcode != null ? " zipPostcode=" + zipPostcode + "," : "") +
			(stateProvinceCounty != null ? " stateProvinceCounty=" + stateProvinceCounty + "," : "") +
			(country != null ? " country=" + country + "," : "") +
			(otherAddressDetails != null ? " otherAddressDetails=" + otherAddressDetails + "," : "") +
			(studentsList != null ? " studentsList=" + studentsList + "," : "") +
			(teachersList != null ? " teachersList=" + teachersList + "," : "") +
			(studentAddressesList != null ? " studentAddressesList=" + studentAddressesList + "," : "") +
			"}";
	}

}